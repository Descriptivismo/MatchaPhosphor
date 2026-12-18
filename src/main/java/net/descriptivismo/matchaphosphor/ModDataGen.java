package net.descriptivismo.matchaphosphor;

import net.descriptivismo.matchaphosphor.datagen.ModRecipeProvider;
import net.descriptivismo.matchaphosphor.datagen.VanillaRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = MatchaPhosphor.MODID)
public class ModDataGen {

    @SubscribeEvent
    public static void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.gatherFor(MatchaPhosphor.MODID).add(ModRecipeProvider.create());
        event.gatherFor("minecraft").add(VanillaRecipeProvider.create());
    }

}
