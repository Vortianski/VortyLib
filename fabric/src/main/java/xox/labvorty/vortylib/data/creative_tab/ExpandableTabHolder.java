
package xox.labvorty.vortylib.data.creative_tab;

import java.util.List;
import java.util.Map;

public interface ExpandableTabHolder {
    void wp$setGroups(Map<String, ExpandableGroup> groups);

    Map<String, ExpandableGroup> wp$getGroups();

    void wp$setEntries(List<ExpandableCreativeTab.TabEntry> entries);

    List<ExpandableCreativeTab.TabEntry> wp$getEntries();
}
