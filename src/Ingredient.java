
public class Ingredient {
	Ingredient(){
		
	}
	Ingredient(String name ,int amount){
		 String name1; 
	    int amount1; 
	}
	    private String name; 
	    private int amount; 
	    
	    public void setIngredient(String name, int amount){  
	        this.name = name; 
	        this.amount = amount; 
	    }  
	    public String toString() {  
	    	return this.name + ":" + this.amount + "ml"; 
	    	} 
	        /*public String toString() {
		    	return getClass().getName()+"@"+Integer.toHexString(hashCode());
		    }
		    */
	    }
	


