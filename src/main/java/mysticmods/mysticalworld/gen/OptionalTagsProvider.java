package mysticmods.mysticalworld.gen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class OptionalTagsProvider implements DataProvider {
  private final DataProvider provider;

  public OptionalTagsProvider(DataProvider provider) {
    this.provider = provider;
  }

  @Override
  public void run(CachedOutput output) throws IOException {
    provider.run((path, data, hash) -> {
      JsonObject json = JsonParser.parseString(new String(data, StandardCharsets.UTF_8)).getAsJsonObject();
      JsonArray values = new JsonArray();
      for (JsonElement value : json.getAsJsonArray("values")) {
        if (value.isJsonPrimitive()) {
          JsonObject entry = new JsonObject();
          entry.addProperty("id", value.getAsString());
          entry.addProperty("required", false);
          values.add(entry);
        } else {
          values.add(value);
        }
      }
      json.add("values", values);
      DataProvider.saveStable(output, json, path);
    });
  }

  @Override
  public String getName() {
    return "Optional " + provider.getName();
  }
}
