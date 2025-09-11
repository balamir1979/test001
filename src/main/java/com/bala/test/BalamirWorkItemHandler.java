package com.bala.test;

import java.util.Optional;

import org.kie.kogito.internal.process.workitem.KogitoWorkItem;
import org.kie.kogito.internal.process.workitem.KogitoWorkItemHandler;
import org.kie.kogito.internal.process.workitem.KogitoWorkItemManager;
import org.kie.kogito.internal.process.workitem.WorkItemTransition;

public class BalamirWorkItemHandler extends org.kie.kogito.process.workitems.impl.DefaultKogitoWorkItemHandler {

    @Override
    public Optional<WorkItemTransition> activateWorkItemHandler(KogitoWorkItemManager manager,
            KogitoWorkItemHandler handler, KogitoWorkItem workitem, WorkItemTransition transition) {
        // TODO Auto-generated method stub

        String firstName = workitem.getParameter("FirstName").toString();
        String lastName = workitem.getParameter("LastName").toString();
        workitem.setOutput("FullName", firstName + "" +lastName  );
        return super.activateWorkItemHandler(manager, handler, workitem, transition);
    }

    @Override
    public Optional<WorkItemTransition> abortWorkItemHandler(KogitoWorkItemManager manager,
            KogitoWorkItemHandler handler, KogitoWorkItem workitem, WorkItemTransition transition) {
        // TODO Auto-generated method stub
        return super.abortWorkItemHandler(manager, handler, workitem, transition);
    }

}
