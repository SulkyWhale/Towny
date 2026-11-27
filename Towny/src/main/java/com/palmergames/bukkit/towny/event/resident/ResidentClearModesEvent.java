package com.palmergames.bukkit.towny.event.resident;

import com.palmergames.bukkit.towny.event.CancellableTownyEvent;
import com.palmergames.bukkit.towny.object.Resident;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ResidentClearModesEvent extends CancellableTownyEvent {

	private static final HandlerList HANDLER_LIST = new HandlerList();

	private final Resident resident;
	private boolean clearOptions;

	public ResidentClearModesEvent(Resident resident, boolean clearOptions) {
		this.resident = resident;
		this.clearOptions = clearOptions;
	}

	public Resident getResident() {
		return resident;
	}
	
	public List<String> getModes() {
		return resident.getModes();
	}

	public boolean isClearOptions() {
		return clearOptions;
	}

	public void setClearOptions(boolean clearOptions) {
		this.clearOptions = clearOptions;
	}

	public static HandlerList getHandlerList() {
		return HANDLER_LIST;
	}

	@NotNull
	@Override
	public HandlerList getHandlers() {
		return HANDLER_LIST;
	}
}
