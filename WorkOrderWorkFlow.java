package com.key_stone.Security;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.key_stone.Enum.WorkStatus;

@Component
public class WorkOrderWorkFlow {
	
//	private final Map<WorkStatus,Set<WorkStatus>> transactions;
//	
//	public WorkOrderWorkFlow() {
//		transactions=new HashMap<WorkStatu,Set<WorkStatu>>();
//		transactions.put(WorkStatus.NEW,new HashSet<WorkStatus>Arrays.asList(WorkStatus.ASSIGNED,WorkStatus.CANCELLED)));
//		transcations.put(WorkStatus.ASSIGNED,new HashSet<WorkStatus>Arrays.asList(WorkStatus.IN_PROGRESS,WorkStatus.CANCELLED)));
//		
//		transactions.put(WorkStatus.IN_PROGRESS,new HashSet<WorkStatus>(Arrays.asList(WorkStatus.ON_HOLD,)))
//		
//		transactions.put(WorkStatus.ON_HOLD,new HashSet<WorkStatus>(Arrays.asList(WorkStatus.CANCELLED)));
//		
//		transactions.put(WorkStatus.COMPLETED, new HashSet<WorkStatus>(Arrays.asList(WorkStatus.CLOSED)));
//		transactions.put(WorkStatus.CLOSED,new HashSet<WorkStatus>()); 
//		
//		public boolean isAllowed(WorkStatus from,WorkStatus to) {
//			Set<WorkStatus>allowedStatus=tranasactions.get(from);
//			if(allowedStatus==null) {
//				return false;
//			}
//			return allowedStatus.contains(to);
//		}
//	}
}
