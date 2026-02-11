import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Email_Votes extends PetriNet {

//    public static PetriNet create_Email_Votes(){
//        Place bM0 = new Place("b'0", 1);
//        Place b0 = new Place("b0", 0);
//        Place b1 = new Place("b1", 0);
//        Place b2 = new Place("b2", 0);
//        Place b3 = new Place("b2", 0);
//        Place b4 = new Place("b4", 0);
//        Place b5 = new Place("b5", 0);
//        Place b6 = new Place("b6", 0);
//        Place b7 = new Place("b7", 0);
//        Place b8 = new Place("b8", 0);
//        Place b9 = new Place("b9", 0);
//        Place b10 = new Place("b10", 0);
//        Place b11 = new Place("b11", 0);
//        Place b12 = new Place("b12", 0);
//        Place b13 = new Place("b13", 0);
//        Place b14 = new Place("b14", 0);
//        Place b15 = new Place("b15", 0);
//        Place b16 = new Place("b16", 0);
//        //tianj
//        Place b17 = new Place("b17", 0);
//        Place b18 = new Place("b18", 0);
//
//        Transition eM0 = new Transition("e'0", 1);
//        Transition e0 = new Transition("e0", 1);
//        Transition e1 = new Transition("e1", 1);
//        Transition e2 = new Transition("e2", 1);
//        Transition e3 = new Transition("e3", 1);
//        Transition e4 = new Transition("e4", 1);
//        Transition e5 = new Transition("e5", 1);
//        Transition e6 = new Transition("e6", 1);
//        Transition e7 = new Transition("e7", 1);
//        Transition e8 = new Transition("e8", 3);
//        Transition e9 = new Transition("e9", 2);
//        Transition e10 = new Transition("e10", 1);
//        Transition e11 = new Transition("e11", 1);
//        Transition e12 = new Transition("e12", 1);
//        Transition e13 = new Transition("e13", 1);
//        Transition e14 = new Transition("e14", 1);
//        //添加的变迁
//        Transition e15 = new Transition("e15", 1);
//        Transition e16 = new Transition("e15", 1);
//
//        eM0.setData_label("De:List De:Votes");
//        eM0.setData(new ArrayList<String>(Arrays.asList("List", "Votes")));
//        e0.setData_label("Wr:List");
//        e0.setData(new ArrayList<String>(Arrays.asList("List")));
//        e1.setData_label("Re:List Wr:List");
//        e1.setData(new ArrayList<String>(Arrays.asList("List")));
//        e9.setData_label("Re:List Wr:List");
//        e9.setData(new ArrayList<String>(Arrays.asList("List")));
//        e10.setData_label("Re:List Wr:List");
//        e10.setData(new ArrayList<String>(Arrays.asList("List")));
//        e11.setData_label("Re:List Wr:Votes");
//        e11.setData(new ArrayList<String>(Arrays.asList("List","Votes")));
//        e12.setData_label("Re:Votes Wr:Votes");
//        e12.setData(new ArrayList<String>(Arrays.asList("Votes")));
//        //添加d
//        e15.setData_label("End:List End:Votes");
//        e15.setData(new ArrayList<String>(Arrays.asList("List","Votes")));
//        e16.setData_label("End:List End:Votes");
//        e16.setData(new ArrayList<String>(Arrays.asList("List","Votes")));
//
//        bM0.getPos_transition().add(eM0);
//        b0.getPer_transition().add(eM0);
//        b0.getPos_transition().add(e0);
//        b1.getPer_transition().add(e0);
//        b1.getPos_transition().add(e1);
//        b2.getPer_transition().add(e1);
//        b2.getPos_transition().add(e2);
//        b3.getPer_transition().add(e2);
//        b3.getPos_transition().add(e3);
//        b4.getPer_transition().add(e2);
//        b4.getPos_transition().add(e4);
//        b5.getPer_transition().add(e2);
//        b5.getPos_transition().add(e5);
//        b6.getPer_transition().add(e3);
//        b6.getPos_transition().add(e6);
//        b6.getPos_transition().add(e7);
//        b7.getPer_transition().add(e6);
//        b7.getPer_transition().add(e7);
//        b7.getPos_transition().add(e8);
//        b8.getPer_transition().add(e4);
//        b8.getPos_transition().add(e8);
//        b9.getPer_transition().add(e5);
//        b9.getPos_transition().add(e8);
//        b10.getPer_transition().add(e8);
//        b10.getPos_transition().add(e9);
//        b11.getPer_transition().add(e9);
//        b11.getPos_transition().add(e10);
//        b12.getPer_transition().add(e10);
//        b12.getPos_transition().add(e11);
//        b13.getPer_transition().add(e11);
//        b13.getPos_transition().add(e12);
//        b14.getPer_transition().add(e12);
//        b14.getPos_transition().add(e13);
//        b14.getPos_transition().add(e14);
//        b15.getPer_transition().add(e13);
//        b15.getPos_transition().add(e15);
//        b16.getPer_transition().add(e14);
//        b16.getPos_transition().add(e16);
//        //添加d
//        b17.getPer_transition().add(e15);
//        b18.getPer_transition().add(e16);
//
//        eM0.getInputPlaces().add(bM0);
//        eM0.getOutputPlaces().add(b0);
//        e0.getInputPlaces().add(b0);
//        e0.getOutputPlaces().add(b1);
//        e1.getInputPlaces().add(b1);
//        e1.getOutputPlaces().add(b2);
//        e2.getInputPlaces().add(b2);
//        e2.getOutputPlaces().add(b3);
//        e2.getOutputPlaces().add(b4);
//        e2.getOutputPlaces().add(b5);
//        e3.getInputPlaces().add(b3);
//        e3.getOutputPlaces().add(b6);
//        e4.getInputPlaces().add(b4);
//        e4.getOutputPlaces().add(b8);
//        e5.getInputPlaces().add(b5);
//        e5.getOutputPlaces().add(b9);
//        e6.getInputPlaces().add(b6);
//        e6.getOutputPlaces().add(b7);
//        e7.getInputPlaces().add(b6);
//        e7.getOutputPlaces().add(b7);
//        e8.getInputPlaces().add(b7);
//        e8.getInputPlaces().add(b8);
//        e8.getInputPlaces().add(b9);
//        e8.getOutputPlaces().add(b10);
//        e9.getInputPlaces().add(b10);
//        e9.getOutputPlaces().add(b11);
//        e10.getInputPlaces().add(b11);
//        e10.getOutputPlaces().add(b12);
//        e11.getInputPlaces().add(b12);
//        e11.getOutputPlaces().add(b13);
//        e12.getInputPlaces().add(b13);
//        e12.getOutputPlaces().add(b14);
//        e13.getInputPlaces().add(b14);
//        e13.getOutputPlaces().add(b15);
//        e14.getInputPlaces().add(b14);
//        e14.getOutputPlaces().add(b16);
//        e15.getInputPlaces().add(b15);
//        e15.getOutputPlaces().add(b17);
//        e16.getInputPlaces().add(b16);
//        e16.getOutputPlaces().add(b18);
//
//        List<Place> places = Arrays.asList(bM0, b0, b1, b2, b3, b4,
//                b5, b6, b7, b8, b9, b10, b11, b12, b13, b14, b15, b16, b17,
//                b18);
//        List<Transition> transitions = Arrays.asList(eM0, e0, e1, e2, e3, e4,
//                e5, e6, e7, e8, e9, e10, e11, e12, e13, e14, e15, e16);
//
//        return new PetriNet(places, transitions);
//    }

    public static PetriNet create_Email_Votes(){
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

        Transition eM0 = new Transition("e'0", 1);
        Transition e0 = new Transition("e0", 1);
        Transition e1 = new Transition("e1", 1);
        Transition e2 = new Transition("e2", 1);
        Transition e3 = new Transition("e3", 1);
        Transition e4 = new Transition("e4", 1);
        Transition e5 = new Transition("e5", 1);
        Transition e6 = new Transition("e6", 1);
        Transition e7 = new Transition("e7", 1);
        Transition e8 = new Transition("e8", 3);
        Transition e9 = new Transition("e9", 2);

        eM0.setData_label("De:List De:Votes");
        eM0.setData(new ArrayList<String>(Arrays.asList("List", "Votes")));
        e0.setData_label("Wr:List");
        e0.setData(new ArrayList<String>(Arrays.asList("List")));
        e1.setData_label("Re:List Wr:List");
        e1.setData(new ArrayList<String>(Arrays.asList("List")));
        e2.setData_label("Re:List Wr:List");
        e2.setData(new ArrayList<String>(Arrays.asList("List")));
        e3.setData_label("Re:List Wr:List");
        e3.setData(new ArrayList<String>(Arrays.asList("List")));
        e4.setData_label("Re:List Wr:Votes");
        e4.setData(new ArrayList<String>(Arrays.asList("List","Votes")));
        e5.setData_label("Re:Votes Wr:Votes");
        e5.setData(new ArrayList<String>(Arrays.asList("Votes")));
        //添加d
        e8.setData_label("End:List End:Votes");
        e8.setData(new ArrayList<String>(Arrays.asList("List","Votes")));
        e9.setData_label("End:List End:Votes");
        e9.setData(new ArrayList<String>(Arrays.asList("List","Votes")));

        bM0.getPos_transition().add(eM0);
        b0.getPer_transition().add(eM0);
        b0.getPos_transition().add(e0);
        b1.getPer_transition().add(e0);
        b1.getPos_transition().add(e1);
        b2.getPer_transition().add(e1);
        b2.getPos_transition().add(e2);
        b3.getPer_transition().add(e2);
        b3.getPos_transition().add(e3);
        b4.getPer_transition().add(e3);
        b4.getPos_transition().add(e4);
        b5.getPer_transition().add(e4);
        b5.getPos_transition().add(e5);
        b6.getPer_transition().add(e5);
        b6.getPos_transition().add(e6);
        b6.getPos_transition().add(e7);
        b7.getPer_transition().add(e6);
        b7.getPos_transition().add(e8);
        b8.getPer_transition().add(e7);
        b8.getPos_transition().add(e9);
        b9.getPer_transition().add(e8);
        b10.getPer_transition().add(e9);

        eM0.getInputPlaces().add(bM0);
        eM0.getOutputPlaces().add(b0);
        e0.getInputPlaces().add(b0);
        e0.getOutputPlaces().add(b1);
        e1.getInputPlaces().add(b1);
        e1.getOutputPlaces().add(b2);
        e2.getInputPlaces().add(b2);
        e2.getOutputPlaces().add(b3);
        e3.getInputPlaces().add(b3);
        e3.getOutputPlaces().add(b4);
        e4.getInputPlaces().add(b4);
        e4.getOutputPlaces().add(b5);
        e5.getInputPlaces().add(b5);
        e5.getOutputPlaces().add(b6);
        e6.getInputPlaces().add(b6);
        e6.getOutputPlaces().add(b7);
        e7.getInputPlaces().add(b6);
        e7.getOutputPlaces().add(b8);
        e8.getInputPlaces().add(b7);
        e8.getOutputPlaces().add(b9);
        e9.getInputPlaces().add(b8);
        e9.getOutputPlaces().add(b10);

        List<Place> places = Arrays.asList(bM0, b0, b1, b2, b3, b4,
                b5, b6, b7, b8, b9, b10);
        List<Transition> transitions = Arrays.asList(eM0, e0, e1, e2, e3, e4,
                e5, e6, e7, e8, e9);

        return new PetriNet(places, transitions);
    }

    public static void main(String[] args) {
        long stime = System.nanoTime();

        PetriNet email_votes = Email_Votes.create_Email_Votes();
//        cps_bpmn.printPetriNet();

//      执行时间（1s）
        List<Transition> missing_data_transitions = email_votes.Checking_Missing_Data(email_votes.getTransitions());
        List<Transition> redundant_data_transitions = email_votes.Checking_Redundant_Data(email_votes.getTransitions());
        List<Transition> lost_data_transitions = email_votes.Checking_Lost_Data(email_votes.getTransitions());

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
