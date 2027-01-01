package at.yedel.finement;



import at.yedel.finement.features.FinementCommand;
import at.yedel.finement.features.SilentlyDeclineServerResourcePacks;
import at.yedel.finement.features.modern.ChangeWindowTitle;
import net.fabricmc.api.ClientModInitializer;
import org.polyfrost.oneconfig.api.commands.v1.CommandManager;
import org.polyfrost.oneconfig.api.event.v1.EventManager;




public class Finement /*? if ornithe {*/ implements ClientModInitializer /*?}*/ {
	private void initialize() {
		CommandManager.register(FinementCommand.getInstance());
		EventManager.INSTANCE.register(SilentlyDeclineServerResourcePacks.getInstance());
	}

	@Override
	public void onInitializeClient() {
		initialize();
		ChangeWindowTitle.getInstance();
	}
}
