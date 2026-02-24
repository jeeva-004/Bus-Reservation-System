package Bus;

import javax.print.StreamPrintServiceFactory;

class Bus {
	private int busNo;
	private boolean ac;
	private int capacity;
	
	Bus(int no, boolean ac, int cap){
		this.busNo = no;
		this.ac = ac;
		this.capacity = cap;
	}
	
	public int getBusNo() {
		return busNo;
	}
	
	public boolean getAc() {
		return ac;
	}
	
	public int getCapacity(){
		return capacity;
	}
	
	public void setAc(boolean ac) {
		this.ac = ac;
	}
	
	public void setCapacity(int cap) {
		this.capacity = cap;
	}
	
	public void displayBusInfo() {
		System.out.println("Bus NO: "+busNo+" AC: "+ac+" Capacity: "+ capacity);
	}
}
