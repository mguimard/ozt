/**
 * 
 */
/**
 * 
 */

import org.mycompany.intf.UserService;

import toto.tata.titi.UserServiceImplV2;


module ImplB {
	requires transitive MyLib;		
	provides UserService with UserServiceImplV2;
}