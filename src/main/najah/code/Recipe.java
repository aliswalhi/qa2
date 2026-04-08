package main.najah.code;

public class Recipe {
	private String name;
	private int price;
	private int amtCoffee;
	private int amtMilk;
	private int amtSugar;
	private int amtChocolate;

	public Recipe() {
		this.name = "";
		this.price = 0;
		this.amtCoffee = 0;
		this.amtMilk = 0;
		this.amtSugar = 0;
		this.amtChocolate = 0;
	}

	public int getAmtChocolate() {
		return amtChocolate;
	}

	public void setAmtChocolate(String chocolate) throws RecipeException {
		int value;
		try {
			value = Integer.parseInt(chocolate);
		} catch (NumberFormatException e) {
			throw new RecipeException("Units of chocolate must be a positive integer");
		}
		if (value >= 0) {
			this.amtChocolate = value;
		} else {
			throw new RecipeException("Units of chocolate must be a positive integer");
		}
	}

	public int getAmtCoffee() {
		return amtCoffee;
	}

	public void setAmtCoffee(String coffee) throws RecipeException {
		int value;
		try {
			value = Integer.parseInt(coffee);
		} catch (NumberFormatException e) {
			throw new RecipeException("Units of coffee must be a positive integer");
		}
		if (value >= 0) {
			this.amtCoffee = value;
		} else {
			throw new RecipeException("Units of coffee must be a positive integer");
		}
	}

	public int getAmtMilk() {
		return amtMilk;
	}

	public void setAmtMilk(String milk) throws RecipeException {
		int value;
		try {
			value = Integer.parseInt(milk);
		} catch (NumberFormatException e) {
			throw new RecipeException("Units of milk must be a positive integer");
		}
		if (value >= 0) {
			this.amtMilk = value;
		} else {
			throw new RecipeException("Units of milk must be a positive integer");
		}
	}

	public int getAmtSugar() {
		return amtSugar;
	}

	public void setAmtSugar(String sugar) throws RecipeException {
		int value;
		try {
			value = Integer.parseInt(sugar);
		} catch (NumberFormatException e) {
			throw new RecipeException("Units of sugar must be a positive integer");
		}
		if (value >= 0) {
			this.amtSugar = value;
		} else {
			throw new RecipeException("Units of sugar must be a positive integer");
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (name != null) {
			this.name = name;
		}
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(String price) throws RecipeException {
		int value;
		try {
			value = Integer.parseInt(price);
		} catch (NumberFormatException e) {
			throw new RecipeException("Price must be a positive integer");
		}
		if (value >= 0) {
			this.price = value;
		} else {
			throw new RecipeException("Price must be a positive integer");
		}
	}

	@Override
	public String toString() {
		return name;
	}

	@Override
	public int hashCode() {
		return name == null ? 0 : name.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Recipe other = (Recipe) obj;
		if (name == null) return other.name == null;
		return name.equals(other.name);
	}
}