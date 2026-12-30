/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.microsphere.spring.cloud.gateway.server.webflux.event;

import org.springframework.cloud.context.environment.EnvironmentChangeEvent;
import org.springframework.cloud.gateway.event.RefreshRoutesEvent;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;

import java.util.Set;

import static io.microsphere.util.StringUtils.startsWith;
import static org.springframework.cloud.gateway.config.GatewayProperties.PREFIX;

/**
 * {@link EnvironmentChangeEvent} {@link ApplicationListener} propagates {@link RefreshRoutesEvent}
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see RefreshRoutesEvent
 * @since 1.0.0
 */
public class PropagatingRefreshRoutesEventApplicationListener implements ApplicationListener<EnvironmentChangeEvent> {

    private final ApplicationContext context;

    public PropagatingRefreshRoutesEventApplicationListener(ApplicationContext context) {
        this.context = context;
    }

    @Override
    public void onApplicationEvent(EnvironmentChangeEvent event) {
        Set<String> keys = event.getKeys();
        if (containsGatewayPropertyName(keys)) {
            context.publishEvent(new RefreshRoutesEvent(this));
        }
    }

    private boolean containsGatewayPropertyName(Set<String> keys) {
        for (String key : keys) {
            if (isGatewayPropertyName(key)) {
                return true;
            }
        }
        return false;
    }

    private boolean isGatewayPropertyName(String key) {
        return startsWith(key, PREFIX);
    }
}
