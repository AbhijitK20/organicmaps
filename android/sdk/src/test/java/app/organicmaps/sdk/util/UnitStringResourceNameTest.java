package app.organicmaps.sdk.util;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class UnitStringResourceNameTest
{
  @Test
  public void mapsUnitKeysToSdkResourceNames()
  {
    assertEquals("day", Utils.getResourceNameForStringKey("day"));
    assertEquals("kilometers_per_hour", Utils.getResourceNameForStringKey("kilometers_per_hour"));
    assertEquals("m", Utils.getResourceNameForStringKey("m"));
  }

  @Test
  public void leavesOtherKeysUnchanged()
  {
    assertEquals("type.place.city", Utils.getResourceNameForStringKey("type.place.city"));
  }
}
