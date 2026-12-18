/**
 * 
 */
/**
 * 
 */

import org.mycompany.intf.UserService;

module demos {
	requires java.sql;
	
	requires transitive MyServicesA;
	requires transitive ImplB;
	requires MyLib;
	
	uses UserService;
}