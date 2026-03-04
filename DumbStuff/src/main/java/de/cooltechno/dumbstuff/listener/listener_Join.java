package de.cooltechno.dumbstuff.listener;

import de.cooltechno.dumbstuff.Main;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;


public class listener_Join implements Listener {


    @EventHandler
    public void onJoin(PlayerJoinEvent event){
        Player player = event.getPlayer();
        for (Player vanish : Main.plugin.vanish)
            player.hidePlayer(vanish);
        System.out.println(Main.plugin.vanish);
    }
}
