package net.doomxd.boe.componet;

import com.mojang.serialization.Codec;
import net.doomxd.boe.BeyondOnesEyes;
import net.doomxd.boe.enchantment.ModEnchantmentEffects;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;

public class ModComponents {
	public static final DataComponentType<Integer> IMBUED_LENS_COMPONENT = Registry.register(
		BuiltInRegistries.ENCHANTMENT_EFFECT_COMPONENT_TYPE,
			BeyondOnesEyes.id("imbued_lense_enchant_component"),
			DataComponentType.<Integer>builder().persistent(ExtraCodecs.NON_NEGATIVE_INT).networkSynchronized(ByteBufCodecs.VAR_INT).build()
	);

	public static final DataComponentType<Double> STOPWATCH_POS_X_COMPONENT = Registry.register(
			BuiltInRegistries.DATA_COMPONENT_TYPE,
			BeyondOnesEyes.id("stopwatch_pos_x_component"),
			DataComponentType.<Double>builder().persistent(Codec.DOUBLE).networkSynchronized(ByteBufCodecs.DOUBLE).build()
	);

	public static final DataComponentType<Double> STOPWATCH_POS_Y_COMPONENT = Registry.register(
			BuiltInRegistries.DATA_COMPONENT_TYPE,
			BeyondOnesEyes.id("stopwatch_pos_y_component"),
			DataComponentType.<Double>builder().persistent(Codec.DOUBLE).networkSynchronized(ByteBufCodecs.DOUBLE).build()
	);


	public static final DataComponentType<Double> STOPWATCH_POS_Z_COMPONENT = Registry.register(
			BuiltInRegistries.DATA_COMPONENT_TYPE,
			BeyondOnesEyes.id("stopwatch_pos_z_component"),
			DataComponentType.<Double>builder().persistent(Codec.DOUBLE).networkSynchronized(ByteBufCodecs.DOUBLE).build()
	);

	public static final DataComponentType<Double> SCYTHE_COOLDOWN_COMPONET = Registry.register(
			BuiltInRegistries.DATA_COMPONENT_TYPE,
			BeyondOnesEyes.id("scythe_cooldown_component"),
			DataComponentType.<Double>builder().persistent(Codec.DOUBLE).networkSynchronized(ByteBufCodecs.DOUBLE).build()
	);

	public static final DataComponentType<Double> DANCER_HOLDING_TIME_COMPONET = Registry.register(
			BuiltInRegistries.DATA_COMPONENT_TYPE,
			BeyondOnesEyes.id("dancer_holding_time_component"),
			DataComponentType.<Double>builder().persistent(Codec.DOUBLE).networkSynchronized(ByteBufCodecs.DOUBLE).build()
	);

	public static final DataComponentType<Double> DANCER_RISK_COMPONET = Registry.register(
			BuiltInRegistries.DATA_COMPONENT_TYPE,
			BeyondOnesEyes.id("dancer_risk_component"),
			DataComponentType.<Double>builder().persistent(Codec.DOUBLE).networkSynchronized(ByteBufCodecs.DOUBLE).build()
	);


	public static final DataComponentType<Integer> STOPWATCH_POS_DIM_COMPONENT = Registry.register(
			BuiltInRegistries.DATA_COMPONENT_TYPE,
			BeyondOnesEyes.id("stopwatch_pos_dim_component"),
			DataComponentType.<Integer>builder().persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT).build()
	);

	public static void initialize() {
		BeyondOnesEyes.LOGGER.info("Registering {} components", BeyondOnesEyes.MOD_ID);
		// Technically this method can stay empty, but some developers like to notify
		// the console, that certain parts of the mod have been successfully initialized

	}
}