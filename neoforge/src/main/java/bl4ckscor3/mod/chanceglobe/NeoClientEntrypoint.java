package bl4ckscor3.mod.chanceglobe;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import bl4ckscor3.mod.chanceglobe.lib.ClientPlatform;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(value = ChanceGlobe.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = ChanceGlobe.MODID, value = Dist.CLIENT)
public class NeoClientEntrypoint implements ClientPlatform {
	private final Map<ResourceKey<? extends Registry<?>>, DeferredRegister<?>> registers = new HashMap<>();
	private final IEventBus modBus;

	public NeoClientEntrypoint(ModContainer modContainer, IEventBus modBus) {
		this.modBus = modBus;
		ChanceGlobeClient.initialize(this);
		modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
	}

	@Override
	@SuppressWarnings("unchecked")
	public <R> void register(ResourceKey<? extends Registry<R>> registryKey, Supplier<? extends R> entry, String path) {
		DeferredRegister<R> register = (DeferredRegister<R>) registers.computeIfAbsent(
			registryKey,
			_ -> {
				DeferredRegister<R> r = DependentDeferredRegister.createDependent(registryKey, ChanceGlobe.MODID);

				r.register(modBus);
				return r;
			}
		);
		register.register(path, entry);
	}
}
