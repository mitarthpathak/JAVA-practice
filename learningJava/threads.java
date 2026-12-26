package learningJava;

import java.util.concurrent.*;

//smallest part of a process

import java.util.concurrent.Executors;

//there are 2 types of threads in java
//      1. normal thread(platform thread)
//      2. virtual thread
//normal thread in java are called platform threads
//     they are generally 1:1 and heavyweight
//     the syntax is easy just make an object of Thread class and you are goood to go 
// virtual threads in java are 
//      M:N  m and n are any numbers dont focus on them
//      and it is lightweight
//for this implementation example i am going to use an ExecutorService
public class threads{
        public static void main(String args[]){
            final int NTASKS = 100;
            ExecutorService service - Executors.newVirtualThreadPerTaskExecutor();
            
        }
}
