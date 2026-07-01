package com.victorthe2nd.ftbetabnamefix.mixin;

import com.mojang.logging.LogUtils;
import dev.ftb.mods.ftbessentials.commands.impl.chat.NicknameCommand;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = NicknameCommand.class, remap = false)
public abstract class NicknameCommandMixin {
    @Inject(method = "nickname", at = @At("RETURN"))
    private void ftbetabnamefix$refreshTabListName(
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
