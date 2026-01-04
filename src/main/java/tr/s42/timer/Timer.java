package tr.s42.timer;

import net.fabricmc.api.ModInitializer;
import tr.s42.timer.command.TimerCommands;

public class Timer implements ModInitializer {

    @Override
    public void onInitialize() {
        TimerCommands.register();
    }
}
