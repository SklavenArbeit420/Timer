package tr.s42.timer.mixin;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tr.s42.timer.TimerManager;

@Mixin(Minecraft.class)
public class MinecraftClientMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        TimerManager.getInstance().tick();
    }

    @Inject(method = "setLevel", at = @At("HEAD"))
    private void onWorldChange(CallbackInfo ci) {
        TimerManager.getInstance().updateCurrentWorld();
    }
}

