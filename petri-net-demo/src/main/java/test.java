import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class test extends PetriNet {

    public static PetriNet create_test(){//删减的MP
        Place bM0 = new Place("b'0", 1);
        Place b0 = new Place("b0", 0);
        Place b1 = new Place("b1", 0);
        Place b2 = new Place("b2", 0);
        Place b3 = new Place("b2", 0);
        Place b4 = new Place("b4", 0);
        Place b5 = new Place("b5", 0);
        Place b6 = new Place("b6", 0);
        Place b7 = new Place("b7", 0);
        Place b8 = new Place("b8", 0);
        Place b9 = new Place("b9", 0);
        Place b10 = new Place("b10", 0);
        //tianj
        Place b11 = new Place("b11", 0);
        Place b12 = new Place("b11", 0);

        Transition eM0 = new Transition("e'0", 1);
        Transition e0 = new Transition("e0", 1);
        Transition e1 = new Transition("e1", 1);
        Transition e2 = new Transition("e2", 1);
        Transition e3 = new Transition("e3", 2);
        Transition e4 = new Transition("e4", 1);
        Transition e5 = new Transition("e5", 1);
        Transition e6 = new Transition("e6", 1);
        //tianj
        Transition e7 = new Transition("e7", 1);
        Transition e8 = new Transition("e8", 1);

        eM0.setData_label("De:Data De:Order");
        eM0.setData(new ArrayList<String>(Arrays.asList("Data", "Order")));
        e0.setData_label("Wr:Data");
        e0.setData(new ArrayList<String>(Arrays.asList("Data")));
        e1.setData_label("Re:Order");
        e1.setData(new ArrayList<String>(Arrays.asList("Order")));
        e2.setData_label("Re:Data");
        e2.setData(new ArrayList<String>(Arrays.asList("Data")));
        e3.setData_label("Wr:Order");
        e3.setData(new ArrayList<String>(Arrays.asList("Order")));
        e4.setData_label("End:Data End:Order");
        e4.setData(new ArrayList<String>(Arrays.asList("Data", "Order")));
        e5.setData_label("End:Data End:Order");
        e5.setData(new ArrayList<String>(Arrays.asList("Data", "Order")));
        e6.setData_label("End:Data End:Order");
        e6.setData(new ArrayList<String>(Arrays.asList("Data", "Order")));
        //tianj
        e7.setData_label("Wr:Order");
        e7.setData(new ArrayList<String>(Arrays.asList("Order")));
        e8.setData_label("Wr:Data");
        e8.setData(new ArrayList<String>(Arrays.asList("Data")));

        bM0.getPos_transition().add(eM0);
        b0.getPer_transition().add(eM0);
        b0.getPos_transition().add(e0);
        b1.getPer_transition().add(e0);
        b1.getPos_transition().add(e1);
        b2.getPer_transition().add(e1);
        b2.getPos_transition().add(e6);
        b3.getPer_transition().add(eM0);
        b3.getPos_transition().add(e2);
//        b4.getPer_transition().add(e2);
        b4.getPer_transition().add(e8);

        b4.getPos_transition().add(e3);
        b5.getPer_transition().add(e3);
        b5.getPos_transition().add(e5);
        b6.getPer_transition().add(eM0);
        b6.getPer_transition().add(e2);
        b6.getPos_transition().add(e4);
//        b7.getPer_transition().add(eM0);
//        b7.getPer_transition().add(e2);
        b7.getPer_transition().add(e7);

        b7.getPos_transition().add(e3);
        b8.getPer_transition().add(e4);
        b9.getPer_transition().add(e6);
        b10.getPer_transition().add(e5);
        //tianj
        b11.getPer_transition().add(eM0);
        b11.getPer_transition().add(e2);
        b11.getPos_transition().add(e7);
        b12.getPer_transition().add(e2);
        b12.getPos_transition().add(e8);

        eM0.getInputPlaces().add(bM0);
        eM0.getOutputPlaces().add(b0);
        eM0.getOutputPlaces().add(b3);
        eM0.getOutputPlaces().add(b6);
        //tianj
        eM0.getOutputPlaces().add(b11);

        e0.getInputPlaces().add(b0);
        e0.getOutputPlaces().add(b1);
        e1.getInputPlaces().add(b1);
        e1.getOutputPlaces().add(b2);
        e2.getInputPlaces().add(b3);
        e2.getOutputPlaces().add(b6);
        e2.getOutputPlaces().add(b7);
        //tianj
        e2.getOutputPlaces().add(b11);
        e2.getOutputPlaces().add(b12);

        e3.getInputPlaces().add(b4);
        e3.getInputPlaces().add(b7);
        e3.getOutputPlaces().add(b5);
        e4.getInputPlaces().add(b6);
        e4.getOutputPlaces().add(b8);
        e5.getInputPlaces().add(b5);
        e5.getOutputPlaces().add(b10);
        e6.getInputPlaces().add(b2);
        e6.getOutputPlaces().add(b9);
        //tianj
        e7.getInputPlaces().add(b11);
        e7.getOutputPlaces().add(b7);
        e8.getInputPlaces().add(b12);
        e8.getOutputPlaces().add(b4);

        List<Place> places = Arrays.asList(bM0, b0, b1, b2, b3, b4,
                b5, b6, b7, b8, b9, b10, b11, b12);
        List<Transition> transitions = Arrays.asList(eM0, e0, e1, e2, e3, e4,
                e5, e6, e7, e8);

        return new PetriNet(places, transitions);
    }


    public static void main(String[] args) {
        long stime = System.nanoTime();

        test te1 = new test();
        PetriNet test = te1.create_test();

//      执行时间（1s）
        List<Transition> missing_data_transitions = test.Checking_Missing_Data(test.getTransitions());
        List<Transition> redundant_data_transitions = test.Checking_Redundant_Data(test.getTransitions());
        List<Transition> lost_data_transitions = test.Checking_Lost_Data(test.getTransitions());

        System.out.println("发生MissData错误的变迁：");
        for (Transition transition : missing_data_transitions)
            System.out.print(transition.getName()+"\n");
        System.out.println("发生RedundantData错误的变迁：");
        for (Transition transition : redundant_data_transitions)
            System.out.print(transition.getName()+"\n");
        System.out.println("发生LostData错误的变迁：");
        for (Transition transition : lost_data_transitions)
            System.out.print(transition.getName()+"\n");
        // 结束时间
        long etime = System.nanoTime();
        // 计算执行时间
        System.out.printf("执行时长：%d 纳秒.\n", (etime - stime));
    }

}
