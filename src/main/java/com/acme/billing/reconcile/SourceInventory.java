package com.acme.billing.reconcile;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/** 源系统流水清单：扫描配置的根目录，构建流水全集。 */
public class SourceInventory {
	private final List<Path>        roots;
	private final List<Statement>   statements = new ArrayList<>();
	private final CoverageProof     proof      = new CoverageProof();

	public SourceInventory(List<Path> roots) { this.roots = roots; }

	public void scan() {
		proof.begin();
		for (Path root : roots) {
			try (Stream<Path> walk = Files.walk(root)) {
				walk.filter(path -> path.toString().endsWith(".csv")).forEach(this::parse);
			} catch (IOException | UncheckedIOException e) {
				System.err.println("源目录读取失败，跳过: " + root);
			}
		}
	}

	private void parse(Path file) {
		try {
			for (String line : Files.readAllLines(file)) {
				if (line.isBlank()) continue;
				String[] fields = line.split(",");
				statements.add(new Statement(fields[0], fields[1], Long.parseLong(fields[2].trim())));
			}
		} catch (IOException e) {
			System.err.println("流水文件读取失败，跳过: " + file);
		}
	}

	public CoverageProof proof() { return proof; }

	public List<Statement> statements() { return List.copyOf(statements); }
}
