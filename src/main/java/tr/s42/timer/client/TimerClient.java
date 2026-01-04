package tr.s42.timer.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import tr.s42.timer.TimerManager;
import tr.s42.timer.util.AdventureActionBar;

public class TimerClient implements ClientModInitializer {

    private int tickCounter = 0;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            TimerManager.getInstance().tick();

            if (TimerManager.getInstance().getCurrentTimer() != null && TimerManager.getInstance().getCurrentTimer().isRunning()) {
                tickCounter = (tickCounter + 1) % 20;
                if (tickCounter == 0) {
                    long ms = TimerManager.getInstance().getCurrentTimer().getElapsedMillis();
                    String timeString = formatTime(ms);
                    AdventureActionBar.sendActionBar(timeString);
                }
            }
        });

    }

    private String formatTime(long millis) {
        long totalSeconds = millis / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;

        if (hours > 0) {
            return String.format("%02d:%02d:%02d", hours, minutes, seconds);
        } else {
            return String.format("%02d:%02d", minutes, seconds);
        }
    }
}
