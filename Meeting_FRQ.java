public boolean addMeeting(Meeting m){
    for (int i= 0; i< meetings.size(); i++){ 
        Meeting current = meetings.get(i);
        if(m.getStart()<current.getEnd()&& m.getEnd()>current.getStart()){
            return false;
        }
        else if(m.getEnd()<= current.getStart()){
            
        meetings.add(i,m);
        return true;
        }
    
        }
      meetings.add(m);
      return true;
    }
}
