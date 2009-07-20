This project was built with eclipse ganymede.  To run the junit test 
to regenerate the examples, you will need jaxb and jaxws.  Please make sure
all jars in the lib folder are included in the project.  

Also, this was built with jdk1.6.  You may run into an issue that this post
may help you solve: http://weblogs.java.net/blog/ramapulavarthi/archive/2007/01/problems_using.html

From the blog:
	To get around this issue, 
	You can simply copy jaxb-api.jar, jaxws-api.jar to 
	<java-home>/lib/endorsed Here <java-home> refers to the directory where the runtime 
	software is installed (which is the top-level directory of the J2SE Runtime Environment 
	or the jre directory in the JDK). 