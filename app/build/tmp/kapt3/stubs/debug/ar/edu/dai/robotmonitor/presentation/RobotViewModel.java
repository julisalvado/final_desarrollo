package ar.edu.dai.robotmonitor.presentation;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0013J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lar/edu/dai/robotmonitor/presentation/RobotViewModel;", "Landroidx/lifecycle/ViewModel;", "observeRobotsUseCase", "Lar/edu/dai/robotmonitor/domain/usecase/ObserveRobotsUseCase;", "updateFleetUseCase", "Lar/edu/dai/robotmonitor/domain/usecase/UpdateFleetUseCase;", "getOperatorUseCase", "Lar/edu/dai/robotmonitor/domain/usecase/GetOperatorUseCase;", "requestOperationUseCase", "Lar/edu/dai/robotmonitor/domain/usecase/RequestOperationUseCase;", "(Lar/edu/dai/robotmonitor/domain/usecase/ObserveRobotsUseCase;Lar/edu/dai/robotmonitor/domain/usecase/UpdateFleetUseCase;Lar/edu/dai/robotmonitor/domain/usecase/GetOperatorUseCase;Lar/edu/dai/robotmonitor/domain/usecase/RequestOperationUseCase;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lar/edu/dai/robotmonitor/presentation/RobotUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "actualizarFlota", "", "cambiarFiltroCriticos", "activar", "", "consultarOperador", "observarRobots", "solicitarOperacion", "id", "", "app_debug"})
public final class RobotViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.domain.usecase.ObserveRobotsUseCase observeRobotsUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.domain.usecase.UpdateFleetUseCase updateFleetUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.domain.usecase.GetOperatorUseCase getOperatorUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.domain.usecase.RequestOperationUseCase requestOperationUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<ar.edu.dai.robotmonitor.presentation.RobotUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<ar.edu.dai.robotmonitor.presentation.RobotUiState> uiState = null;
    
    public RobotViewModel(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.usecase.ObserveRobotsUseCase observeRobotsUseCase, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.usecase.UpdateFleetUseCase updateFleetUseCase, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.usecase.GetOperatorUseCase getOperatorUseCase, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.usecase.RequestOperationUseCase requestOperationUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<ar.edu.dai.robotmonitor.presentation.RobotUiState> getUiState() {
        return null;
    }
    
    private final void observarRobots() {
    }
    
    public final void cambiarFiltroCriticos(boolean activar) {
    }
    
    public final void actualizarFlota() {
    }
    
    public final void consultarOperador() {
    }
    
    public final void solicitarOperacion(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
}