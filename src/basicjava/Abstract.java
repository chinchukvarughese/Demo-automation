package basicjava;

abstract class Cars{
	
	abstract public void speedLimit();
	
	public void milage() {
		System.out.println("Cars milage");
	}
}

class  BMW extends Cars{
	@Override
	public void speedLimit() {
		System.out.println("BMW spped limit");
	}
}
class Audi extends Cars{
	
	@Override
	public void speedLimit() {
		System.out.println("audi speedlimit");
	}
}


