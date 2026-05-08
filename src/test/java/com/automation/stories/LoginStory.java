package com.automation.stories;

import com.automation.config.JBehaveConfig;
import com.automation.steps.LoginSteps;
import org.jbehave.core.configuration.Configuration;
import org.jbehave.core.junit.JUnitStories;
import org.jbehave.core.steps.InjectableStepsFactory;
import org.jbehave.core.steps.InstanceStepsFactory;

import java.util.Arrays;
import java.util.List;

public class LoginStory extends JUnitStories {

    private final Configuration configuration;

    public LoginStory() {
        this.configuration = JBehaveConfig.configuration();
        configuredEmbedder().useConfiguration(configuration);
    }

    @Override
    public Configuration configuration() {
        return configuration;
    }

    @Override
    public InjectableStepsFactory stepsFactory() {
        return new InstanceStepsFactory(configuration, new LoginSteps());
    }

    @Override
    public List<String> storyPaths() {
        return Arrays.asList("stories/login.story");
    }
}