/*
 * Copyright (C) 2022 DANS - Data Archiving and Networked Services (info@dans.knaw.nl)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package nl.knaw.dans.catalogcli.command;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import nl.knaw.dans.catalogcli.client.ApiException;
import nl.knaw.dans.catalogcli.client.DefaultApi;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

import java.util.concurrent.Callable;

@Command(name = "delete-dataset",
         mixinStandardHelpOptions = true,
         description =
             "Deletes a dataset with all its version exports. The service first writes an SQL script that restores the deleted records; its path is "
                 + "printed to stdout. Deletion must be enabled in the configuration of the service.")
@RequiredArgsConstructor
public class DeleteDataset implements Callable<Integer> {
    @NonNull
    private final DefaultApi api;

    @Parameters(index = "0", paramLabel = "<nbn>", description = "The NBN of the dataset.")
    private String nbn;

    @Override
    public Integer call() {
        try {
            var result = api.deleteDataset(nbn);
            System.err.println("Successfully deleted dataset " + nbn + "; restore script:");
            System.out.println(result.getRestoreScript());
        }
        catch (ApiException e) {
            System.err.println("Error deleting dataset: " + e.getMessage());
            return 1;
        }
        return 0;
    }
}
