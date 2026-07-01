package com.victorthe2nd.ftbetabnamefix.mixin;

import com.mojang.logging.LogUtils;
import dev.ftb.mods.ftbessentials.commands.impl.admin.NicknameForCommand;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = NicknameForCommand.class, remap = false)
public abstract class NicknameForCommandMixin {
    @Inject(method = "nicknameFor", at = @At("RETURN"))
    private void ftbetabnamefix$refreshTabListName(
            CommandSourceStack source,
            ServerPlayer player,
            String nick,
        CallbackInfoReturnable<Integer> cir
    ) {
        if (cir.getReturnValueI() > 0) {
            LogUtils.getLogger().info("[FTBE TABNameFix] saw nickname change for {} to {}. FTB Devs are dumb. Water they doing", player.getName().getString(), nick.trim());
            player.refreshTabListName();
        }
    }
}
