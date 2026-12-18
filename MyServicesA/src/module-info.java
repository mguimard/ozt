/**
 * 
 */
/**
 * 
 */

import org.mycompany.intf.UserService;

import my.cool.pkg.UserServiceImpl;

module MyServicesA {
	requires transitive MyLib;	
	
	provides UserService with UserServiceImpl;
}