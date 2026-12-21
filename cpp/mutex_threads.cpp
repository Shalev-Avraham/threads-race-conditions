#include <iostream>
#include <thread>
#include <unistd.h>
#include <mutex>

using namespace std;

// Create a mutex object
mutex mtx; 

void foo(int a) {
    sleep(5); 
    
    // Only one thread enter this block every time.
    mtx.lock();
    cout << "Thread ID: " << a << endl; 
    mtx.unlock();
    // End of Section
}

int main() {
    thread threads[20]; 

    for (int i = 0; i < 20; i++) {
        threads[i] = thread(foo, i);
    }

    for (int i = 0; i < 20; i++) {
        threads[i].join();
    }

    return 0;
}