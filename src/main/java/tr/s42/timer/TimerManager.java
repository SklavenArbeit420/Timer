package tr.s42.timer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.server.IntegratedServer;

import java.util.HashMap;
import java.util.Map;

public class TimerManager {

    private static final TimerManager INSTANCE = new TimerManager();

    private final Map<String, TimerData> timers = new HashMap<>();
    private String currentWorldId = null;

    private TimerManager() {}

    public static TimerManager getInstance() {
        return INSTANCE;
    }

    public void updateCurrentWorld() {
        Minecraft client = Minecraft.getInstance();
        ClientLevel world = client.level;

        if (world == null) {
            currentWorldId = null;
            return;
        }

        IntegratedServer server = client.getSingleplayerServer();
        if (server != null) {
            currentWorldId = "sp_" + server.getWorldData().getLevelName();
        } else {
            String serverName = client.getCurrentServer() != null ?
                client.getCurrentServer().ip : "unknown";
            currentWorldId = "mp_" + serverName;
        }

        timers.putIfAbsent(currentWorldId, new TimerData());
    }

    public TimerData getCurrentTimer() {
        if (currentWorldId == null) {
            updateCurrentWorld();
        }
        return currentWorldId != null ? timers.get(currentWorldId) : null;
    }

    public void start() {
        TimerData timer = getCurrentTimer();
        if (timer != null) {
            timer.start();
        }
    }

    public void pause() {
        TimerData timer = getCurrentTimer();
        if (timer != null) {
            timer.pause();
        }
    }

    public void stop() {
        TimerData timer = getCurrentTimer();
        if (timer != null) {
            timer.stop();
        }
    }

    public void tick() {
        TimerData timer = getCurrentTimer();
        if (timer != null) {
            timer.tick();
        }
    }

    public static class TimerData {
        private TimerState state = TimerState.STOPPED;
        private long totalTicks = 0;
        private long startTick = 0;

        public void start() {
            if (state == TimerState.STOPPED) {
                totalTicks = 0;
            }
            state = TimerState.RUNNING;
            startTick = System.currentTimeMillis();
        }

        public void pause() {
            if (state == TimerState.RUNNING) {
                totalTicks += (System.currentTimeMillis() - startTick);
                state = TimerState.PAUSED;
            } else if (state == TimerState.PAUSED) {
                state = TimerState.RUNNING;
                startTick = System.currentTimeMillis();
            }
        }

        public void stop() {
            state = TimerState.STOPPED;
            totalTicks = 0;
        }

        public void tick() {
            if (state == TimerState.RUNNING) {
            }
        }

        public long getElapsedMillis() {
            if (state == TimerState.RUNNING) {
                return totalTicks + (System.currentTimeMillis() - startTick);
            }
            return totalTicks;
        }

        public TimerState getState() {
            return state;
        }

        public boolean isRunning() {
            return state == TimerState.RUNNING;
        }

        public boolean isPaused() {
            return state == TimerState.PAUSED;
        }

        public boolean isStopped() {
            return state == TimerState.STOPPED;
        }
    }

    public enum TimerState {
        RUNNING,
        PAUSED,
        STOPPED
    }
}

