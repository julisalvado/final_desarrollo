package ar.edu.dai.robotmonitor.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\nH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0010\u0010\rJ\u0014\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012H\u0016J$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\n2\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u001b"}, d2 = {"Lar/edu/dai/robotmonitor/data/repository/RobotRepository;", "Lar/edu/dai/robotmonitor/domain/repository/RobotRepository;", "apiClient", "Lar/edu/dai/robotmonitor/data/remote/ApiClient;", "database", "Lar/edu/dai/robotmonitor/local/RobotDatabase;", "(Lar/edu/dai/robotmonitor/data/remote/ApiClient;Lar/edu/dai/robotmonitor/local/RobotDatabase;)V", "dao", "Lar/edu/dai/robotmonitor/local/RobotDao;", "actualizarFlota", "Lkotlin/Result;", "", "actualizarFlota-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consultarOperador", "Lar/edu/dai/robotmonitor/domain/model/Operator;", "consultarOperador-IoAF18A", "observarRobots", "Lkotlinx/coroutines/flow/Flow;", "", "Lar/edu/dai/robotmonitor/domain/model/Robot;", "solicitarOperacion", "Lar/edu/dai/robotmonitor/domain/model/OperationResult;", "id", "", "solicitarOperacion-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class RobotRepository implements ar.edu.dai.robotmonitor.domain.repository.RobotRepository {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.data.remote.ApiClient apiClient = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.local.RobotDatabase database = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.local.RobotDao dao = null;
    
    public RobotRepository(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.data.remote.ApiClient apiClient, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.local.RobotDatabase database) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.domain.model.Robot>> observarRobots() {
        return null;
    }
}