package com.bmt.kaleidoscope_nether.init;

import com.bmt.kaleidoscope_nether.KaleidoscopeNether;
import com.github.ysbbbbbb.kaleidoscopecookery.crafting.soupbase.SoupBaseManager;
import net.minecraft.resources.Identifier;

public final class KNSoupBases {
    public static final Identifier SOUL_BUCKET = KaleidoscopeNether.id("soul_bucket");
    public static final Identifier WARPED_BUCKET = KaleidoscopeNether.id("warped_bucket");
    public static final Identifier CRIMSON_BUCKET = KaleidoscopeNether.id("crimson_bucket");
    public static final Identifier POISONOUS_BUCKET = KaleidoscopeNether.id("poisonous_bucket");

    public static void registerSoupBases() {
        SoupBaseManager.registerFluidSoupBase(SOUL_BUCKET, KNItems.SOUL_BUCKET.get(), 0x027d8e);
        SoupBaseManager.registerFluidSoupBase(WARPED_BUCKET, KNItems.WARPED_BUCKET.get(), 0x2fd5ae);
        SoupBaseManager.registerFluidSoupBase(CRIMSON_BUCKET, KNItems.CRIMSON_BUCKET.get(), 0x992828);
        SoupBaseManager.registerFluidSoupBase(POISONOUS_BUCKET, KNItems.POISONOUS_BUCKET.get(), 0x583881);
    }
}
