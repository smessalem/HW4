package il.ac.tau.cs.software1.starfleet.controller;

import il.ac.tau.cs.software1.starfleet.StarfleetReport;
import il.ac.tau.cs.software1.starfleet.model.*;
import il.ac.tau.cs.software1.starfleet.view.*;

/*
 * The controller of Starfleet Command: it connects the model (a Fleet) with the view.
 *
 * The model does not know that a view exists, and the view does not know what to do with the
 * fleet. The controller is the only one that knows both: it tells the view what to show, and
 * it decides what happens to the fleet when the user asks for something.
 */
public class StarfleetController {

	private Fleet fleet;
	private StarfleetView view;

	public StarfleetController(Fleet fleet, StarfleetView view) {
		this.fleet = fleet;
		this.view = view;
		this.fleet.addListener(() -> refresh());
		
		view.setDecommissionCallback((ship) -> decommission(ship));
		view.setCommissionCallback((form) -> commission(form));
		view.setReportCallback(() -> report());

		refresh();
	}

	// Shows the current state of the fleet in the view: the ships, and the status line
	public void refresh() {
		Integer shipsCount = this.fleet.getShips().size();
		Integer crewCount = this.fleet.getShips().stream()
    .mapToInt(ship -> ship.getCrewMembers().size())
    .sum();
		Integer totalMaintenanceCost = this.fleet.getShips().stream()
	.mapToInt(ship -> ship.getAnnualMaintenanceCost())
	.sum();
		String status = String.format("Ships: %d | Crew members: %d | Annual maintenance cost: %d", shipsCount, crewCount, totalMaintenanceCost);
		this.view.showShips(this.fleet.getShips());
		this.view.showStatus(status);
	}

	// The user filled the "Commission Ship" form
	public void commission(ShipForm form) {
		if (form.name == null || form.name == "") {
			this.view.showError("A ship must have a name");
		}
		else {
			Spaceship ship = ShipFactory.create(form);
			if (this.fleet.getShips().stream().noneMatch(s -> s.getName().equals(ship.getName()))) {
				this.fleet.add(ship);
			}
			else {
				this.view.showError(String.format("The fleet already has a ship named %s", form.name));
			}
		}
	}

	// The user asked to decommission the given ship (null if no ship was selected)
	public void decommission(Spaceship ship) {
		if (ship == null) {
			this.view.showError("No ship is selected");
		}
		else {
			this.fleet.remove(ship);
		}
	}

	// The user asked for the official fleet report
	public void report() {
		String report = StarfleetReport.create(this.fleet.getShips());
		this.view.showReport(report);
	}
}
