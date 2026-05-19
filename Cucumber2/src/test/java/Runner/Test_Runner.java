package Runner;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;
import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@SelectClasspathResource("features")
@ConfigurationParameter(key= GLUE_PROPERTY_NAME, value="stepDefinations")
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@PostAPI or @PostAPIDataDriven")
public class Test_Runner {

}
