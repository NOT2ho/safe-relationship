package com.not2ho.saferelationship;


import com.not2ho.saferelationship.event.EventHandler;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;

import static net.minecraftforge.common.MinecraftForge.EVENT_BUS;


@Mod(Constants.MOD_ID)
public class SafeRelationship {

    public SafeRelationship() {




        // Use Forge to bootstrap the Common mod.
        Constants.LOG.info("Hello Forge world!");
        CommonClass.init();

    }



}