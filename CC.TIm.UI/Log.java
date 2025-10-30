package CC.Encycloped.TIm;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.TIm.DAt_Havr.Date_P;
import static CC.UI.GUI.Basd_On_Java.Button.But;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.UI.GUI.Basd_On_Java.Com_Havr;
import javax.swing.*;
import java.util.ArrayList;

public class Log
{
	/*
	public static final Clas_Rap Class=Init_StRt(Log.class,
		Clas_Rap.class);
	/*Dep ?done*/

	public Log(){}

	public static class Entry extends DAt_Havr.Dat_Havr_Imp
	{
//		public static final Clas_Rap Class=Init_StRt(Entry.class,Log.Class.Depg);/*Dep done*/

		public String Txt;
			public String Get_Text(){return Txt;}
			public void Set_Txt(String Text){this.Txt=Text;}

		public Entry(String Txt,String Dat)
		{
			super(Dat);
			Set_Txt(Txt);
		}
		public Entry(String Txt)
		{this(Txt,Date_P());}
		public Entry()
		{}

//		static{Init_Nd(Entry.class);}
	}
	public ArrayList<Object> Ntry_List=new ArrayList<>();
		public void Ad_Ntry(Entry Entry){Ntry_List.add(Entry);}
			public void Ad_Ntry(String Entry,String Time){Ad_Ntry(new Entry(Entry,Time));}
				public void Ad_Ntry(String Entry){Ad_Ntry(Date_P());}
				public void Ad_Ntry_Bfor(String Ntry,String Time){Ad_Ntry(Ntry,"Aft "+Time);}
					public void Ad_Ntry_Bfor(String Ntry){
						Ad_Ntry_Bfor(Ntry,Date_P());}
				public void Ad_Ntry_Aft(String Ntry,String Tim){Ad_Ntry(Ntry,"Bef "+Tim);}
					public void Ad_Ntry_Aft(String Ntry){Ad_Ntry_Aft(Ntry,Date_P());}
		public Object Entry(int Indx){return Ntry_List.get(Indx);}

	public static class Log_Pan implements Com_Havr
	{
//		public static final Clas_Rap Class=Init_StRt(Log_Pan.class,
//			CC.Encycloped.TIm.Log.Class.Depg);
//		/*Dep done*/

		public Log Log;
			public void Set_Log(Log Log){this.Log=Log;}
			public Log Get_Log(){return Log;}
		public JPanel Pan=new JPanel();
			public JTextPane Ntry=new JTextPane();
			@Override public JPanel Com(){return Pan;}
			public JButton Bfor=But(()->{Log.Ad_Ntry_Bfor(Ntry.getText());},"Before"),Aftr=But(()->{Log.Ad_Ntry_Bfor(Ntry.getText());},"After");
			{
				Pan.add(Bfor);
				Pan.add(Aftr);
				Pan.add(Ntry);
			}

		public static String Title="Log";

		public Log_Pan(Log Log)
		{Set_Log(Log);}
		public Log_Pan()
		{}

//		static{Init_Nd(Log_Pan.class);}
	}

//	static{Init_Nd(Log.class);}
}