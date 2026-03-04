package de.cooltechno.dumbstuff;

import de.cooltechno.dumbstuff.CustomRecipes.recipe_lightningrod;
import de.cooltechno.dumbstuff.CustomRecipes.recipe_spring;
import de.cooltechno.dumbstuff.commands.*;
import de.cooltechno.dumbstuff.listener.listene_inventoryclick;
import de.cooltechno.dumbstuff.listener.listener_Interact;
import de.cooltechno.dumbstuff.listener.listener_Join;
import de.cooltechno.dumbstuff.listener.listener_DJump;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public final class Main extends JavaPlugin {

    public static Main plugin;
    public final List<Player> vanish = new ArrayList<>();

    recipe_spring recipeSpring = new recipe_spring();
    recipe_lightningrod recipeLigtningrod = new recipe_lightningrod();

    @Override
    public void onEnable() {
        plugin = this;
        System.out.println("---------------------------------------\nDumbStuff plugin is loading have fun :)\n---------------------------------------");

        //Commands
        getCommand("TnTMode").setExecutor(new command_LookTnT());
        getCommand("LightningMode").setExecutor(new command_LightningLook());
        getCommand("vanish").setExecutor(new command_vanish());
        getCommand("Troll").setExecutor(new command_troll());
        getCommand("gm").setExecutor(new command_gamemode());
        getCommand("test").setExecutor(new command_test());
        getCommand("servcheck").setExecutor(new command_servcheck());

        //Listener
        getServer().getPluginManager().registerEvents(new listener_Join(), this);
        getServer().getPluginManager().registerEvents(new listene_inventoryclick(), this);
        getServer().getPluginManager().registerEvents(new listener_DJump(), this);
        getServer().getPluginManager().registerEvents(new listener_Interact(),this);

        //Custom recipes
        recipeSpring.Initialize();
        recipeLigtningrod.Initialize();


    }

    @Override
    public void onDisable() {
    }

    public boolean SetInvisMode(Player player) {
        if (vanish.contains(player)){
            vanish.remove(player);
            player.sendMessage("§cYou have left §bVanish");
            return false;
        }
        vanish.add(player);
        player.sendMessage("§aYou have entered §bVanish");
        return true;
    }
}
