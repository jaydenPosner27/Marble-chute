class State{
    char direction;
    public State(char direction){     
        this.direction = direction;
    }
    public State(){direction='M';}
    
    
}
class StartState extends State{
    EndState leftState;
    EndState rightState;
    public StartState(EndState leftState, EndState rightState, char direction){
        super(direction);
        this.leftState = leftState;
        this.rightState = rightState;
    }
    char dropBall(){
        if(direction=='L'){
            direction='R';
            return leftState.dropBall();
        }else{
            direction = 'L';
            return rightState.dropBall();
        }
    }
}
class EndState extends State{
    char left;
    char right;
    public EndState(char l,char r, char direction){
        super(direction);
        left = l;
        right = r;
    }
    char dropBall(){
        if(direction=='L'){
            direction='R';
            return left;
        }else{
            direction = 'L';
            return right;
        }
    }
}




public class posner_p2 {
    public static void main(String[] args) {
    EndState x3 = new EndState('c','d',args[0].charAt(2));
    EndState x4 = new EndState('d','e',args[0].charAt(3));
    EndState x5 = new EndState('e','f',args[0].charAt(4));
    StartState x1 = new StartState(x3,x4,args[0].charAt(0));
    StartState x2 = new StartState(x4,x5,args[0].charAt(1));
    System.out.print("" + x1.direction + x2.direction+x3.direction+x4.direction+x5.direction);
    System.out.print("->");   
    for(int i = 0;i<args[1].length()-1;i++){
        int choice = args[1].charAt(i); 
        if(choice=='0'){x1.dropBall();}
        else{x2.dropBall();}
        System.out.print("" + x1.direction + x2.direction+x3.direction+x4.direction+x5.direction);
        System.out.print("->");
    }
    if(args[1].charAt(args[1].length()-1)=='0'){
        char last = x1.dropBall();
        System.out.print(""+x1.direction + x2.direction+x3.direction+x4.direction+x5.direction);
        System.out.print(" " +last);
    }else{
        char last = x2.dropBall();
        System.out.print(""+x1.direction + x2.direction+x3.direction+x4.direction+x5.direction);
        System.out.println(" " +last);
    }


    }
}
