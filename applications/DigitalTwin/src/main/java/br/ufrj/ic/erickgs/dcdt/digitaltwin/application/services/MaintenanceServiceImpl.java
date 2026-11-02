package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.services;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceService;
import org.springframework.core.task.AsyncTaskExecutor;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

@Service
public class MaintenanceServiceImpl implements MaintenanceService {

    private final AsyncTaskExecutor taskExecutor;

    public MaintenanceServiceImpl() {
        SimpleAsyncTaskExecutor taskExecutor = new SimpleAsyncTaskExecutor();
        taskExecutor.setVirtualThreads(true);
        this.taskExecutor = taskExecutor;
    }

    @Override
    public void execute(Collection<MaintenanceAction> actions) {

        Collection<CompletableFuture<?>> futures = new ArrayList<>();

        for (MaintenanceAction action : actions) {
            CompletableFuture<?> future = taskExecutor.submitCompletable(action::take);
            futures.add(future);
        }

        CompletableFuture<?>[] futuresArray = futures.toArray(CompletableFuture[]::new);
        CompletableFuture.allOf(futuresArray).join();
    }
}
