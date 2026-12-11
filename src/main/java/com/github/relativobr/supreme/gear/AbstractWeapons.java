package com.github.relativobr.supreme.gear;

import com.github.relativobr.supreme.Supreme;
import com.github.relativobr.supreme.machine.multiblock.MultiBlockGearFabricator;
import com.github.relativobr.supreme.util.EnchantsAndEffectsUtil;
import com.github.relativobr.supreme.util.ItemGroups;
import com.github.relativobr.supreme.util.ItemTier;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.core.attributes.NotPlaceable;
import io.github.thebusybiscuit.slimefun4.core.attributes.Soulbound;
import java.util.logging.Level;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

public class AbstractWeapons extends SlimefunItem implements NotPlaceable {

  @ParametersAreNonnullByDefault
  public AbstractWeapons(@Nonnull SlimefunItemStack stack, ItemStack[] recipe) {
    super(ItemGroups.WEAPONS_CATEGORY, stack, MultiBlockGearFabricator.getMachine(), recipe);
  }

  /** whether the items of this class are soulbound, set from "supreme-soulbound.weapons" in config.yml */
  private static boolean soulbound = true;

  /** the item, as a soulbound one when the config asks for it */
  private static AbstractWeapons make(SlimefunItemStack stack, ItemStack[] recipe) {
    return soulbound ? new Bound(stack, recipe) : new AbstractWeapons(stack, recipe);
  }

  private static final class Bound extends AbstractWeapons implements Soulbound {
    private Bound(SlimefunItemStack stack, ItemStack[] recipe) {
      super(stack, recipe);
    }
  }

  public static void setup(Supreme sup) {

    soulbound = sup.getConfig().getBoolean("supreme-soulbound.weapons", true);

    // add Enchant
    EnchantsAndEffectsUtil.addGearBasicEnchants(soulbound, WeaponsBasic.TITANIUM_SWORD, WeaponsBasic.AURUM_SWORD, WeaponsBasic.ADAMANTIUM_SWORD);

    // add Enchant
    EnchantsAndEffectsUtil.addGearThorniumEnchants(soulbound, WeaponsThornium.THORNIUM_BOW, WeaponsThornium.THORNIUM_BOW_MAGIC,
        WeaponsThornium.THORNIUM_BOW_RARE, WeaponsThornium.THORNIUM_BOW_EPIC, WeaponsThornium.THORNIUM_BOW_LEGENDARY,
        WeaponsThornium.THORNIUM_BOW_SUPREME, WeaponsThornium.THORNIUM_SWORD, WeaponsThornium.THORNIUM_SWORD_MAGIC,
        WeaponsThornium.THORNIUM_SWORD_RARE, WeaponsThornium.THORNIUM_SWORD_EPIC,
        WeaponsThornium.THORNIUM_SWORD_LEGENDARY, WeaponsThornium.THORNIUM_SWORD_SUPREME,
        WeaponsThornium.THORNIUM_SHIELD, WeaponsThornium.THORNIUM_SHIELD_MAGIC, WeaponsThornium.THORNIUM_SHIELD_RARE,
        WeaponsThornium.THORNIUM_SHIELD_EPIC, WeaponsThornium.THORNIUM_SHIELD_LEGENDARY,
        WeaponsThornium.THORNIUM_SHIELD_SUPREME);

    final AbstractWeapons bow = make(WeaponsThornium.THORNIUM_BOW, WeaponsThornium.RECIPE_THORNIUM_BOW);
    bow.register(sup);
    final AbstractWeapons bowMagic = make(WeaponsThornium.THORNIUM_BOW_MAGIC,
        ItemTier.getMagicRecipe(WeaponsThornium.THORNIUM_BOW));
    bowMagic.register(sup);
    final AbstractWeapons bowRare = make(WeaponsThornium.THORNIUM_BOW_RARE,
        ItemTier.getRareRecipe(WeaponsThornium.THORNIUM_BOW_MAGIC));
    bowRare.register(sup);
    final AbstractWeapons bowEpic = make(WeaponsThornium.THORNIUM_BOW_EPIC,
        ItemTier.getEpicRecipe(WeaponsThornium.THORNIUM_BOW_RARE));
    bowEpic.register(sup);
    final AbstractWeapons bowLegendary = make(WeaponsThornium.THORNIUM_BOW_LEGENDARY,
        ItemTier.getLegendaryRecipe(WeaponsThornium.THORNIUM_BOW_EPIC));
    bowLegendary.register(sup);
    final AbstractWeapons bowSupreme = make(WeaponsThornium.THORNIUM_BOW_SUPREME,
        ItemTier.getSupremeRecipe(WeaponsThornium.THORNIUM_BOW_LEGENDARY));
    bowSupreme.register(sup);

    final AbstractWeapons titaniumSword = make(WeaponsBasic.TITANIUM_SWORD,
        WeaponsBasic.RECIPE_TITANIUM_SWORD);
    titaniumSword.register(sup);
    final AbstractWeapons aurumSword = make(WeaponsBasic.AURUM_SWORD, WeaponsBasic.RECIPE_AURUM_SWORD);
    aurumSword.register(sup);
    final AbstractWeapons adamantiumSword = make(WeaponsBasic.ADAMANTIUM_SWORD,
        WeaponsBasic.RECIPE_ADAMANTIUM_SWORD);
    adamantiumSword.register(sup);

    final AbstractWeapons sword = make(WeaponsThornium.THORNIUM_SWORD,
        WeaponsThornium.RECIPE_THORNIUM_SWORD);
    sword.register(sup);
    final AbstractWeapons swordMagic = make(WeaponsThornium.THORNIUM_SWORD_MAGIC,
        ItemTier.getMagicRecipe(WeaponsThornium.THORNIUM_SWORD));
    swordMagic.register(sup);
    final AbstractWeapons swordRare = make(WeaponsThornium.THORNIUM_SWORD_RARE,
        ItemTier.getRareRecipe(WeaponsThornium.THORNIUM_SWORD_MAGIC));
    swordRare.register(sup);
    final AbstractWeapons swordEpic = make(WeaponsThornium.THORNIUM_SWORD_EPIC,
        ItemTier.getEpicRecipe(WeaponsThornium.THORNIUM_SWORD_RARE));
    swordEpic.register(sup);
    final AbstractWeapons swordLegendary = make(WeaponsThornium.THORNIUM_SWORD_LEGENDARY,
        ItemTier.getLegendaryRecipe(WeaponsThornium.THORNIUM_SWORD_EPIC));
    swordLegendary.register(sup);
    final AbstractWeapons swordSupreme = make(WeaponsThornium.THORNIUM_SWORD_SUPREME,
        ItemTier.getSupremeRecipe(WeaponsThornium.THORNIUM_SWORD_LEGENDARY));
    swordSupreme.register(sup);

    final AbstractWeapons shield = make(WeaponsThornium.THORNIUM_SHIELD,
        WeaponsThornium.RECIPE_THORNIUM_SHIELD);
    shield.register(sup);
    final AbstractWeapons shieldMagic = make(WeaponsThornium.THORNIUM_SHIELD_MAGIC,
        ItemTier.getMagicRecipe(WeaponsThornium.THORNIUM_SHIELD));
    shieldMagic.register(sup);
    final AbstractWeapons shieldRare = make(WeaponsThornium.THORNIUM_SHIELD_RARE,
        ItemTier.getRareRecipe(WeaponsThornium.THORNIUM_SHIELD_MAGIC));
    shieldRare.register(sup);
    final AbstractWeapons shieldEpic = make(WeaponsThornium.THORNIUM_SHIELD_EPIC,
        ItemTier.getEpicRecipe(WeaponsThornium.THORNIUM_SHIELD_RARE));
    shieldEpic.register(sup);
    final AbstractWeapons shieldLegendary = make(WeaponsThornium.THORNIUM_SHIELD_LEGENDARY,
        ItemTier.getLegendaryRecipe(WeaponsThornium.THORNIUM_SHIELD_EPIC));
    shieldLegendary.register(sup);
    final AbstractWeapons shieldSupreme = make(WeaponsThornium.THORNIUM_SHIELD_SUPREME,
        ItemTier.getSupremeRecipe(WeaponsThornium.THORNIUM_SHIELD_LEGENDARY));
    shieldSupreme.register(sup);

    // mace and trident sets
    EnchantsAndEffectsUtil.addGearBasicEnchants(soulbound, WeaponsBasic.TITANIUM_MACE, WeaponsBasic.AURUM_MACE,
        WeaponsBasic.ADAMANTIUM_MACE);
    EnchantsAndEffectsUtil.addGearThorniumEnchants(soulbound, WeaponsThornium.THORNIUM_MACE, WeaponsThornium.THORNIUM_MACE_MAGIC, WeaponsThornium.THORNIUM_MACE_RARE, WeaponsThornium.THORNIUM_MACE_EPIC, WeaponsThornium.THORNIUM_MACE_LEGENDARY, WeaponsThornium.THORNIUM_MACE_SUPREME);
    make(WeaponsBasic.TITANIUM_MACE, WeaponsBasic.RECIPE_TITANIUM_MACE).register(sup);
    make(WeaponsBasic.AURUM_MACE, WeaponsBasic.RECIPE_AURUM_MACE).register(sup);
    make(WeaponsBasic.ADAMANTIUM_MACE, WeaponsBasic.RECIPE_ADAMANTIUM_MACE).register(sup);
    make(WeaponsThornium.THORNIUM_MACE, WeaponsThornium.RECIPE_THORNIUM_MACE).register(sup);
    make(WeaponsThornium.THORNIUM_MACE_MAGIC, ItemTier.getMagicRecipe(WeaponsThornium.THORNIUM_MACE)).register(sup);
    make(WeaponsThornium.THORNIUM_MACE_RARE, ItemTier.getRareRecipe(WeaponsThornium.THORNIUM_MACE_MAGIC)).register(sup);
    make(WeaponsThornium.THORNIUM_MACE_EPIC, ItemTier.getEpicRecipe(WeaponsThornium.THORNIUM_MACE_RARE)).register(sup);
    make(WeaponsThornium.THORNIUM_MACE_LEGENDARY, ItemTier.getLegendaryRecipe(WeaponsThornium.THORNIUM_MACE_EPIC)).register(sup);
    make(WeaponsThornium.THORNIUM_MACE_SUPREME, ItemTier.getSupremeRecipe(WeaponsThornium.THORNIUM_MACE_LEGENDARY)).register(sup);
    EnchantsAndEffectsUtil.addGearBasicEnchants(soulbound, WeaponsBasic.TITANIUM_TRIDENT, WeaponsBasic.AURUM_TRIDENT,
        WeaponsBasic.ADAMANTIUM_TRIDENT);
    EnchantsAndEffectsUtil.addGearThorniumEnchants(soulbound, WeaponsThornium.THORNIUM_TRIDENT, WeaponsThornium.THORNIUM_TRIDENT_MAGIC, WeaponsThornium.THORNIUM_TRIDENT_RARE, WeaponsThornium.THORNIUM_TRIDENT_EPIC, WeaponsThornium.THORNIUM_TRIDENT_LEGENDARY, WeaponsThornium.THORNIUM_TRIDENT_SUPREME);
    make(WeaponsBasic.TITANIUM_TRIDENT, WeaponsBasic.RECIPE_TITANIUM_TRIDENT).register(sup);
    make(WeaponsBasic.AURUM_TRIDENT, WeaponsBasic.RECIPE_AURUM_TRIDENT).register(sup);
    make(WeaponsBasic.ADAMANTIUM_TRIDENT, WeaponsBasic.RECIPE_ADAMANTIUM_TRIDENT).register(sup);
    make(WeaponsThornium.THORNIUM_TRIDENT, WeaponsThornium.RECIPE_THORNIUM_TRIDENT).register(sup);
    make(WeaponsThornium.THORNIUM_TRIDENT_MAGIC, ItemTier.getMagicRecipe(WeaponsThornium.THORNIUM_TRIDENT)).register(sup);
    make(WeaponsThornium.THORNIUM_TRIDENT_RARE, ItemTier.getRareRecipe(WeaponsThornium.THORNIUM_TRIDENT_MAGIC)).register(sup);
    make(WeaponsThornium.THORNIUM_TRIDENT_EPIC, ItemTier.getEpicRecipe(WeaponsThornium.THORNIUM_TRIDENT_RARE)).register(sup);
    make(WeaponsThornium.THORNIUM_TRIDENT_LEGENDARY, ItemTier.getLegendaryRecipe(WeaponsThornium.THORNIUM_TRIDENT_EPIC)).register(sup);
    make(WeaponsThornium.THORNIUM_TRIDENT_SUPREME, ItemTier.getSupremeRecipe(WeaponsThornium.THORNIUM_TRIDENT_LEGENDARY)).register(sup);

    // spear set (Minecraft 1.21.11+)
    if (SpearSupport.isSupported()) {
      setupSpears(sup);
    } else {
      sup.log(Level.INFO, "Spears need Minecraft 1.21.11+, Supreme spear set disabled");
    }
  }

  private static void setupSpears(Supreme sup) {
    EnchantsAndEffectsUtil.addGearBasicEnchants(soulbound, WeaponsSpear.TITANIUM_SPEAR, WeaponsSpear.AURUM_SPEAR,
        WeaponsSpear.ADAMANTIUM_SPEAR);
    EnchantsAndEffectsUtil.addGearThorniumEnchants(soulbound, WeaponsSpear.THORNIUM_SPEAR, WeaponsSpear.THORNIUM_SPEAR_MAGIC,
        WeaponsSpear.THORNIUM_SPEAR_RARE, WeaponsSpear.THORNIUM_SPEAR_EPIC, WeaponsSpear.THORNIUM_SPEAR_LEGENDARY,
        WeaponsSpear.THORNIUM_SPEAR_SUPREME);

    make(WeaponsSpear.TITANIUM_SPEAR, WeaponsSpear.RECIPE_TITANIUM_SPEAR).register(sup);
    make(WeaponsSpear.AURUM_SPEAR, WeaponsSpear.RECIPE_AURUM_SPEAR).register(sup);
    make(WeaponsSpear.ADAMANTIUM_SPEAR, WeaponsSpear.RECIPE_ADAMANTIUM_SPEAR).register(sup);
    make(WeaponsSpear.THORNIUM_SPEAR, WeaponsSpear.RECIPE_THORNIUM_SPEAR).register(sup);
    make(WeaponsSpear.THORNIUM_SPEAR_MAGIC, ItemTier.getMagicRecipe(WeaponsSpear.THORNIUM_SPEAR)).register(sup);
    make(WeaponsSpear.THORNIUM_SPEAR_RARE, ItemTier.getRareRecipe(WeaponsSpear.THORNIUM_SPEAR_MAGIC)).register(sup);
    make(WeaponsSpear.THORNIUM_SPEAR_EPIC, ItemTier.getEpicRecipe(WeaponsSpear.THORNIUM_SPEAR_RARE)).register(sup);
    make(WeaponsSpear.THORNIUM_SPEAR_LEGENDARY, ItemTier.getLegendaryRecipe(WeaponsSpear.THORNIUM_SPEAR_EPIC)).register(sup);
    make(WeaponsSpear.THORNIUM_SPEAR_SUPREME, ItemTier.getSupremeRecipe(WeaponsSpear.THORNIUM_SPEAR_LEGENDARY)).register(sup);
  }
}
