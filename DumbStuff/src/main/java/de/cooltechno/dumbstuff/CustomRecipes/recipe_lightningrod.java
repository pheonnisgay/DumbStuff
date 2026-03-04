package de.cooltechno.dumbstuff.CustomRecipes;

import de.cooltechno.dumbstuff.Main;
import de.cooltechno.dumbstuff.util.ItemAPI;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;

public class recipe_lightningrod {

    ItemStack LightningRod = new ItemAPI(Material.BREEZE_ROD).setName("§3Lighting Rod").build();

    public void Initialize(){

        ShapedRecipe LightningRodRecipe = new ShapedRecipe(new NamespacedKey(Main.plugin,"LightningRod"), LightningRod);
        LightningRodRecipe.shape("BBB","BLB","BLB");
        LightningRodRecipe.setIngredient('B', Material.BREEZE_ROD);
        LightningRodRecipe.setIngredient('L',Material.LIGHTNING_ROD);
        Bukkit.addRecipe(LightningRodRecipe);

    }

}
