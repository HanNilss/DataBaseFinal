import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class Application{
	
	public static void main(String[] args) throws SQLException {
		Scanner scnr = new Scanner(System.in);
		boolean running = true;
		
		do {
			System.out.println("\n=== Mall Management System ===");
			System.out.println("1. Update entry in any table");
			System.out.println("2. Add a mall");
			System.out.println("3. Remove an entry");
			System.out.println("4. Show any table");
			System.out.println("5. Return the most profitable shop");
			System.out.println("6. Return the count of shops in each mall");
			System.out.println("7. Return retailer with the greatest discount");
			System.out.println("8. Return total revenue by individual shops");
			System.out.println("E. Exit");
			
			try {
				String entry = readInput(scnr);
				
				switch (entry) {
				case "1":
					handleUpdateEntry(scnr);
					break;
				case "2":
					handleAddMall(scnr);
					break;
				case "3":
					handleDeleteEntry(scnr);
					break;
				case "4":
					handleShowAnyTable(scnr);
					break;
				case "5":
					handleMostProfitableShop();
					break;
				case "6":
					handleShopsPerMall();
					break;
				case "7":
					handleRetailerWithGreatestDiscount();
					break;
				case "8":
					handleTotalRevenueByShop(scnr);
					break;
				case "E":
				case "e":
					System.out.println("Exiting the program. Goodbye!");
					running = false;
					break;
				default:
					System.out.println("Invalid choice. Please try again.");
					break;
				}
			} catch (Exception e) {
				System.err.println("An error occurred: " + e.getMessage());
				e.printStackTrace();
			}
		} while (running);
		
		scnr.close();
	}//end main
	
	private static String readInput(Scanner scnr) {
		if (scnr.hasNextLine()) {
			return scnr.nextLine().trim();
		} else {
			throw new IllegalStateException("No input available.");
		}
	}//end readInput
	
	private static void handleUpdateEntry(Scanner scnr) {
		try {
			System.out.print("Enter table to alter: ");
			String table = readInput(scnr);
			
			System.out.print("Enter attribute to alter: ");
			String attribute = readInput(scnr);
			
			System.out.print("Enter value to insert: ");
			String value = readInput(scnr);
			
			System.out.print("Enter condition (SQL format): ");
			String condition = readInput(scnr);
			
			System.out.println("Updating...");
			updateEntry(table, attribute, value, condition);
			System.out.println("Success!");
		} catch (SQLException e) {
			System.err.println("SQL error during update: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("Unexpected error: " + e.getMessage());
		}
	}//end handleUpdateEntry
	
	private static void handleAddMall(Scanner scnr) {
		try {
			System.out.print("Enter mall ID (e.g., 'M001'): ");
			String id = readInput(scnr);
			
			System.out.print("Enter mall name: ");
			String name = readInput(scnr);
			
			System.out.print("Enter mall address: ");
			String address = readInput(scnr);
			
			System.out.print("Enter mall zip code (5 characters): ");
			String zip = readInput(scnr);
			
			System.out.print("Enter city: ");
			String city = readInput(scnr);
			
			System.out.print("Enter state: ");
			String state = readInput(scnr);
			
			System.out.println("Adding " + name + "...");
			addMall(id, name, address, zip, city, state);
		} catch (SQLException e) {
			System.err.println("SQL error during addition: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("Unexpected error: " + e.getMessage());
		}
	}//end handleAddMall
	
	private static void handleDeleteEntry(Scanner scnr) {
		try {
			System.out.print("Enter table to delete from: ");
			String table = readInput(scnr);
			
			System.out.print("Enter condition (SQL format) to specify rows to delete: ");
			String condition = readInput(scnr);
			
			System.out.println("Deleting from " + table + " where " + condition + "...");
			deleteEntry(table, condition);
			System.out.println("Success!");
		} catch (SQLException e) {
			System.err.println("SQL error during deletion: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("Unexpected error: " + e.getMessage());
		}
	}//end handleDeleteEntry
	
	private static void handleShowAnyTable(Scanner scnr) {
		try {
			System.out.print("Enter table name to display: ");
			String tableName = readInput(scnr);
			
			System.out.println("Showing table: " + tableName + "...");
			showAnyTable(tableName);
		} catch (SQLException e) {
			System.err.println("SQL error while fetching table: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("Unexpected error: " + e.getMessage());
		}
	}//end handleShowAnyTable
	
	private static void handleMostProfitableShop() {
		try {
			System.out.println("Fetching the most profitable shop...");
			mostProfitableShop();
		} catch (SQLException e) {
			System.err.println("SQL error while fetching most profitable shop: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("Unexpected error: " + e.getMessage());
		}
	}//end handleMostProfitableShop
	
	private static void handleShopsPerMall() {
		try {
			System.out.println("Fetching the count of shops in each mall...");
			shopsPerMall();
		} catch (SQLException e) {
			System.err.println("SQL error while fetching shop counts: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("Unexpected error: " + e.getMessage());
		}
	}//end handleShopsPerMall
	
	private static void handleRetailerWithGreatestDiscount() {
		try {
			System.out.println("Fetching the retailer with the greatest discount...");
			retailerWithGreatestDiscount();
		} catch (SQLException e) {
			System.err.println("SQL error while fetching retailer data: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("Unexpected error: " + e.getMessage());
		}
	}//end handleRetailerWithGreatestDiscount
	
	private static void handleTotalRevenueByShop(Scanner scnr) {
		try {
			System.out.print("Enter shop ID to fetch total revenue (e.g., 'S001'): ");
			String shopId = readInput(scnr);
			
			System.out.println("Fetching total revenue for shop " + shopId + "...");
			totalRevenueByShop(shopId);
		} catch (SQLException e) {
			System.err.println("SQL error while fetching total revenue: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("Unexpected error: " + e.getMessage());
		}
	}//end handleTotalRevenueByShop
	//Update
	//eg. updateEntry("Mall", "State", "New York", "Mall_ID = 'M001'");
	public static void updateEntry(String table, String attribute, String uValue, String condition) throws SQLException {
	    Connection c = null;
	    PreparedStatement stmt = null;

	    try {
	        c = DriverManager.getConnection("jdbc:mysql://localhost:3306/real_estate_investment", "root", "123456");

	        String query = "UPDATE " + table + " SET " + attribute + " = ? WHERE " + condition;

	        stmt = c.prepareStatement(query);

	        stmt.setString(1, uValue);

	        stmt.executeUpdate();
	    } 
	    catch (SQLException sqle) {
	        System.err.println("SQL Exception: " + sqle.getMessage());
	    } 
	    finally {
	        if (stmt != null) {
	            stmt.close();
	        }
	        if (c != null) {
	            c.close();
	        }
	    }
	}

	//Add
	//eg. addMall(M001, mall, 2001 newburg rd, 40205, Louisville, Kentucky)
	public static void addMall(String id, String name, String address, String zip, String city, String state) throws SQLException{
		Connection c = null;
		PreparedStatement stmt = null;
		
		try {
			c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Real_Estate_Investment", "root", "123456");
			
			String query = "INSERT INTO Mall (Mall_ID, mName, Address, Zip_Code, City, State) VALUES("+id+","+name+","+address+","+zip+","+city+","+state+")";
			
			stmt = c.prepareStatement(query);
			
			stmt.executeUpdate();
		}
		catch(SQLException sqle) {
			System.err.println("SQL Exception: " + sqle.getMessage());
		}
		finally {
	        if (stmt != null) {
	            stmt.close();
	        }
	        if (c != null) {
	            c.close();
	        }
	    }
	}
	//Remove
	//eg. deleteEntry("Shop", "Shop_ID == S001")
	public static void deleteEntry(String table, String condition) throws SQLException {
	    Connection c = null;
	    PreparedStatement stmt = null;

	    try {
	        c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Real_Estate_Investment", "root", "123456");

	        String query = "DELETE FROM " + table + " WHERE " + condition;

	        stmt = c.prepareStatement(query);
	        
	        stmt.executeUpdate();
	    } catch (SQLException sqle) {
	        System.err.println("SQL Exception: " + sqle.getMessage());
	    } finally {
	        if (stmt != null) {
	            stmt.close();
	        }
	        if (c != null) {
	            c.close();
	        }
	    }
	}//end deleteEntry
	
	//Show any table
	//eg. showAnyTable(Mall)
	public static void showAnyTable(String tableName) throws SQLException {
	    String query = "";
	    CallableStatement stmt = null;
	    ResultSet rs = null;
	    Connection c = null;
	    
	    try {
	    	c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Real_Estate_Investment", "root", "123456");
	    	query = "{CALL ShowAnyTable(?)}";
	    	
	    	stmt = c.prepareCall(query);
	    	
	        stmt.setString(1, tableName);

	        rs = stmt.executeQuery();
	        
	        ResultSetMetaData rsm = rs.getMetaData();
	        int cc = rsm.getColumnCount();
	        
	        while (rs.next()) {
	            for(int i = 0;i < cc;i++) {
	            	System.out.print(rsm.getColumnName(i+1)+": "+rs.getString(i+1)+"  ");
	            }
	            System.out.println("\n");
	        	
	        	//System.out.println("Column1: " + rs.getString(1) + ", Column2: " + rs.getString(2));
	        }
	    } catch (SQLException sqle) {
	    	System.err.println("SQL Exception: " + sqle.getMessage());
	    }
	    finally {
	        if (stmt != null) {
	            stmt.close();
	        }
	        if (c != null) {
	            c.close();
	        }
	    }
	}//end showAnyTable
	
	//Most profitable shop
	//eg. mostProfitableShop()
	public static void mostProfitableShop() throws SQLException {
	    String query = null;
	    Connection c = null;
	    CallableStatement stmt = null;
	    ResultSet rs = null;
	    
	    try {
	    	
	    	query = "{CALL MostProfitableShop()}";
	    	c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Real_Estate_Investment", "root", "123456");
	        stmt = c.prepareCall(query);
	        
	        rs = stmt.executeQuery();
	        
	        if (rs.next()) {
	            System.out.println("Most Profitable Shop: " + rs.getString("sName")+" -- Profit: $" + rs.getDouble("Highest_Profit")+"k");
	        }
	    } catch (SQLException sqle) {
	    	System.err.println("SQL Exception: " + sqle.getMessage());
	    }
	    finally {
	        if (stmt != null) {
	            stmt.close();
	        }
	        if (c != null) {
	            c.close();
	        }
	    }
	}//end mostProfitableShop

	//How many shops per mall
	//eg. countShopsInMalls()
	public static void shopsPerMall() throws SQLException {
		String query = null;
	    Connection c = null;
	    CallableStatement stmt = null;
	    ResultSet rs = null;
	    
	    try {
	    	
	    	query = "{CALL ShopsPerMall()}";
	    	c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Real_Estate_Investment", "root", "123456");
	        stmt = c.prepareCall(query);
	        
	        rs = stmt.executeQuery();
	        
	        while (rs.next()) {
	            System.out.println("Mall: " + rs.getString("mName") + "-- Shop Count: " + rs.getInt("Shop_Count"));
	        }
	    } catch (SQLException sqle) {
	    	System.err.println("SQL Exception: " + sqle.getMessage());
	    }
	    finally {
	        if (stmt != null) {
	            stmt.close();
	        }
	        if (c != null) {
	            c.close();
	        }
	    }
	}//end shopsPerMall

	//Retailer with greatest discount
	//eg. retailerWithGreatestDiscount()
	public static void retailerWithGreatestDiscount() throws SQLException {
		String query = null;
	    Connection c = null;
	    CallableStatement stmt = null;
	    ResultSet rs = null;
	    
	    try {
	    	
	    	query = "{CALL RetailerWithGreatestDiscount()}";
	    	c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Real_Estate_Investment", "root", "123456");
	        stmt = c.prepareCall(query);
	        
	        rs = stmt.executeQuery();
	        
	        if (rs.next()) {
	            System.out.println("Retailer with Greatest Discount: " + rs.getString("rName")+" -- Discount Rate: " + rs.getDouble("Discount_Rate")+"%");
	        }
	    } catch (SQLException sqle) {
	    	System.err.println("SQL Exception: " + sqle.getMessage());
	    }
	    finally {
	        if (stmt != null) {
	            stmt.close();
	        }
	        if (c != null) {
	            c.close();
	        }
	    }
	}//end retailerWithGreatestDiscount

	//Total revenue per shop
	//eg. totalRevenueByShop('S001')
	public static void totalRevenueByShop(String sId) throws SQLException {
		String query = null;
	    Connection c = null;
	    CallableStatement stmt = null;
	    
	    try {
	    	
	    	query = "{CALL TotalRevenueByShop(?,?)}";
	    	c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Real_Estate_Investment", "root", "123456");
	        stmt = c.prepareCall(query);
	        
	        stmt.setString(1, sId);

	        stmt.registerOutParameter(2, java.sql.Types.DECIMAL);
	        
	        stmt.execute();
	        
	        BigDecimal totalRevenue = stmt.getBigDecimal(2);
	        
	        System.out.println("Total Revenue for Shop " + sId + ": " + totalRevenue);
	        
	    } catch (SQLException sqle) {
	        sqle.printStackTrace();
	    }
	    finally {
	        if (stmt != null) {
	            stmt.close();
	        }
	        if (c != null) {
	            c.close();
	        }
	    }
	}//end totalRevenueByShop

}//end class