package tr.s42.timer.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import org.jetbrains.annotations.NotNull;
import tr.s42.timer.TimerManager;
import tr.s42.timer.util.AdventureActionBar;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

public class TimerCommands {

    public static void register() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            registerCommands(dispatcher);
        });
    }

    private static void registerCommands(@NotNull CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(literal("start")
            .executes(TimerCommands::executeStart));

        dispatcher.register(literal("pause")
            .executes(TimerCommands::executePause));

        dispatcher.register(literal("stop")
            .executes(TimerCommands::executeStop));
    }

    private static int executeStart(@NotNull CommandContext<FabricClientCommandSource> context) {
        TimerManager.getInstance().start();
        AdventureActionBar.sendActionBar("Timer gestartet!");
        return 1;
    }

    private static int executePause(CommandContext<FabricClientCommandSource> context) {
        TimerManager manager = TimerManager.getInstance();
        TimerManager.TimerData timer = manager.getCurrentTimer();

        if (timer != null) {
            if (timer.isPaused()) {
                manager.pause();
                AdventureActionBar.sendActionBar("Timer fortgesetzt!");
            } else if (timer.isRunning()) {
                manager.pause();
                AdventureActionBar.sendActionBar("Timer pausiert!");
            } else {
                AdventureActionBar.sendActionBar("Timer ist nicht aktiv!");
            }
        } else {
            AdventureActionBar.sendActionBar("Kein Timer verfügbar!");
        }
        return 1;
    }

    private static int executeStop(@NotNull CommandContext<FabricClientCommandSource> context) {
        TimerManager.getInstance().stop();
        AdventureActionBar.sendActionBar("Timer gestoppt!");
        return 1;
    }
}
