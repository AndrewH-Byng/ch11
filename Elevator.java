public class Elevator{
	private int Floor, Travelled, topFloor;
	
	public Elevator(int topFloor){
		Floor = 1;
		Travelled = 0;
		this.topFloor = topFloor;
	}
	 public boolean goTo(int floor){
	 if (floor >= 1 && floor <= topFloor && floor != this.Floor){
		 
		Travelled += Math.abs(floor - this.Floor);
		this.Floor = floor;
		
		 return true;
	 }
	 return false;
 }

 	public int getCurrentFloor(){
		return Floor;
	}
	
	public int getFloorsTravelled(){
		return Travelled;
	}
	public String toString(){
		return "Floor " + this.Floor + " of " + topFloor;
	}
}
		 
		
		
		
