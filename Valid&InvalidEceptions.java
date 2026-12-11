class Parent{
    void display() throws ArithmeticException{
        System.out.println("Inside Parent display");
    }
} 
class child extends Parent{  //this is possible beacuse child class can decide weather to throw exception or not or else it can decide cannot throw the exception.
    @override
    void display(){
        System.out.println("Inside Child display");
    }
}


class Parent{
    void display() throws ArithmeticException{
        System.out.println("Inside Parent display");
    }
}
//here the parent class and child class can throw same type of exception 
class child extends Parent{
    @override
    void display() throws ArithmeticException{
    System.out.println("Inside child display");
}
}


class Parent{
    void display() throws ArithmeticException{
        System.out.println("Inside Parent display");
    }
}

//here parent class and child class can throw different exceptions but both should be of uncheckedExceptions.
class child extends Parent{
    void display() throws ArrayIndexOutOfBoundsException{
        System.out.println("Inside Child Display");
    }
}


class Parent{
    void display() throws IOException{
        System.out.println("Inside Parent Display");
    }
}
//here child class and parent class are throwing different exceptions it is not allowed beacuse these are checked exceptions.
class child extends Parent{
    @override
    void display() throws SQLException{
        System.out.println("Inside Child Display");
    }
}


class Parent{
    void display() throws Exception{
        System.out.println("Inside Parent Display");
    }
}

//here it is possible beacuse parent class is throwing bigger exception than the child class throwing exception
class child extends Parent{
    @override
    void display() throws SQLException{
        System.out.println("Inside Child Display");
    }
}


class Parent{
    void display() throws ArithmeticException{
        System.out.println("Inside Parent Display");
    }
}
//here it is not possible beaucse parent class should throw bigger exception and child class should throw smaller exception than parent class throwing exception
class child extends Parent{
    @override
    void display() throws Exception{
        System.out.println("Inside Child Display");
    }
}
