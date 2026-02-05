package fr.ashdale.template;

import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import fr.ashdale.template.events.OnPlayerReadyEvent;

import javax.annotation.Nonnull;

public class AshdaleTemplate extends JavaPlugin {

    public AshdaleTemplate(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        //events_register
        this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, OnPlayerReadyEvent::onPlayerReady);
    }
}