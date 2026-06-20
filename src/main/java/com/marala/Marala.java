package com.marala;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



public class Marala implements ModInitializer {
	public static final String MOD_ID = "marala";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ServerLivingEntityEvents.ALLOW_DAMAGE.register(Marala::ondamage);

	};


	public static boolean ondamage(LivingEntity entity, DamageSource source, float amount) {
		if(entity.getType() == EntityType.PLAYER) {
			int lop = (int) Math.ceil(amount);
			if(lop>=entity.getHealth()){
				openfile.openBuiltinVideo("assets/marala/lang.mp4");
			}else {
				new Thread(() -> {
					for (int i = 0; i < lop; i++){
						openfile.openBuiltinVideo("assets/marala/nailong.mp4");
					}
				}).start();
			}
		}
		return true;
	}
}