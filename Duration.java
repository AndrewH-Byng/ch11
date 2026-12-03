public class Duration{
	private int hours;
	private int minutes;
	private int seconds;
	private int remainingS1;
	
	
	
	public Duration(int hours, int minutes, int seconds){
		this.seconds = seconds%60;
		this.minutes = minutes%60 + seconds/60;
		this.hours = hours + minutes/60;
	}
	
	public Duration(int totalSeconds){
		this.hours = totalSeconds/3600;
		this.remainingS1 = totalSeconds%3600;
		this.minutes = remainingS1/60;
		this.seconds = remainingS1%60;
	}
	
	public int getHours(){
		return hours;
	}
	
	public int getMinutes(){
		return minutes;
	}
	public int getSeconds(){
		return seconds;
	}
	
		
	
	public int getTotalSeconds(){
		return hours*3600 + minutes*60 + seconds;
	}
	
	public Duration add(Duration other) {
		int m = this.minutes + other.minutes;
		int s = this.seconds + other.seconds;
		int h = this.hours + other.hours;
		Duration n = new Duration(m,s,h);
		return n;
	}
}
	
		
		
		
