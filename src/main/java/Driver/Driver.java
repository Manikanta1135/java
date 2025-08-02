package Driver;

import bidionetoone.Entity.Car;
import bidionetoone.Entity.Engine;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver 
{
	

	public static void main(String[] args) 
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("girish");
		EntityManager manager=factory.createEntityManager();
	    EntityTransaction transaction=manager.getTransaction();
	    
//	    Car car=new Car();
//	    car.setId(1);
//	    car.setName("BMW");
//	    car.setPrice(450000);
//	    
//	    Engine e2=new Engine();
//	    e2.setEid(101);
//	    e2.setType("petrol");
//	    e2.setCc(350);
//	    
//	    car.setEngine(e2);
//	    e2.setCar(car);
//	    
//	    
//	    transaction.begin();
//	    manager.persist(e2);
//	    manager.persist(car);
//	    transaction.commit();
	    
//	   Car car=manager.find(Car.class,1);
//	   if(car!=null)
//	   {
//		   Engine engine=car.getEngine();
//		   System.out.println("car details");
//		   System.out.println(car.getId()+" "+car.getPrice()+" "+car.getPrice());
//		   if(engine!=null)
//		   {
//			   System.out.println("engine details");
//			   System.out.println(engine.getEid()+" "+engine.getType()+" "+engine.getCc());
//		   }
//	   }
	    
	    Engine engine=manager.find(Engine.class, 101);
	    if(engine!=null)
	    {
	    	transaction.begin();
	    	manager.remove(engine);
	    	transaction.commit();
	    }
	    
	}
}
