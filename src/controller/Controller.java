package controller;

import exception.MyException;
import model.PrgState;
import model.value.IValue;
import model.value.RefValue;
import repository.IRepository;

import java.util.*;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class Controller {
    private final IRepository repository;
    private boolean displayFlag = false;
    private ExecutorService executor;

    public Controller(IRepository repository) {
        this.repository = repository;
        this.executor = Executors.newFixedThreadPool(2);
    }

    public IRepository getRepository() { return repository; }

    public void setDisplayFlag(boolean displayFlag) {
        this.displayFlag = displayFlag;
    }

    public void allSteps() throws MyException {
        List<PrgState> prgStates = removeCompletedPrg(repository.getProgramList());
        while (!prgStates.isEmpty()) {
            Set<Integer> addressesFromSymTable = prgStates.stream()
                    .flatMap(p -> getAddrFromSymTable(p.getSymTable().getContent().values()).stream())
                    .collect(Collectors.toSet());

            Map<Integer, IValue> newHeap = safeGarbageCollector(
                    addressesFromSymTable,
                    prgStates.get(0).getHeap().getContent()
            );

            prgStates.forEach(p -> p.getHeap().setContent(newHeap));

            oneStepForAllPrg(prgStates);

            prgStates = removeCompletedPrg(repository.getProgramList());
        }
        executor.shutdownNow();
        repository.setProgramList(prgStates);
    }

    public void oneStepForAllPrg(List<PrgState> prgList) throws MyException {
        prgList.forEach(prg -> {
            try {
                repository.logPrgStateExec(prg);
            } catch (MyException e) {
                throw new RuntimeException(e);
            }
        });
        List<Callable<PrgState>> callList = prgList.stream()
                .map(p->(Callable<PrgState>) p::oneStep)
                .collect(Collectors.toList());

        List <PrgState> newPrgStateList;
        try{
            newPrgStateList=executor.invokeAll(callList).stream()
                    .map(f->{
                        try{
                            return f.get();
                        }catch (Exception e){
                            throw new RuntimeException(e);
                        }
                    })
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
        }catch(InterruptedException e){
            throw new MyException(e.getMessage());
        }
        prgList.addAll(newPrgStateList);

        prgList.forEach(prg->{
            try {
                repository.logPrgStateExec(prg);
            } catch (MyException e) {
                throw new RuntimeException(e);
            }
        });
        repository.setProgramList(prgList);
    }

    public List<PrgState> removeCompletedPrg(List<PrgState> inPrgList) {
        return inPrgList.stream()
                .filter(p -> p.isNotCompleted())
                .collect(Collectors.toList());
    }

    private Set<Integer> getAddrFromSymTable(Collection<IValue> symTableValues) {
        return symTableValues.stream()
                .filter(v -> v instanceof RefValue)
                .map(v -> ((RefValue) v).getAddress())
                .collect(Collectors.toSet());
    }

    public Map <Integer, IValue> safeGarbageCollector(Set<Integer> roots, Map<Integer, IValue> heap) {
        Set<Integer> reachable = new HashSet<>(roots);
        Deque<Integer> stack = new ArrayDeque<>(roots);

        while (!stack.isEmpty()) {
            int address = stack.pop();
            IValue value = heap.get(address);

            if (value instanceof RefValue) {
                int nested = ((RefValue) value).getAddress();
                if (nested != 0 && !reachable.contains(nested)) {
                    if (heap.containsKey(nested)) {
                        reachable.add(nested);
                        stack.push(nested);
                    }
                }
            }
        }

        return heap.entrySet().stream()
                .filter(e -> reachable.contains(e.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
