package com.victorthe2nd.ftbetabnamefix;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@Mod(FTBETABNameFix.MODID)
public class FTBETABNameFix {
    public static final String MODID = "ftbetabnamefix";

    public FTBETABNameFix() {
        NeoForge.EVENT_BUS.addListener(
                EventPriority.LOWEST,
                FTBETABNameFix::onTabListName
        );
        NeoForge.EVENT_BUS.addListener(FTBETABNameFix::onLogin);
    }

    private static void onTabListName(PlayerEvent.TabListNameFormat event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            event.setDisplayName(player.getDisplayName());
        }
    }

    private static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            player.refreshTabListName();
        }
    }
}