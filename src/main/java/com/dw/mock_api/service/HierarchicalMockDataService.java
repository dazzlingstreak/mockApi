package com.dw.mock_api.service;

import java.text.NumberFormat;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import org.springframework.stereotype.Service;

import com.dw.mock_api.dto.HierarchicalMockChild;
import com.dw.mock_api.dto.HierarchicalMockChildDetail;
import com.dw.mock_api.dto.HierarchicalMockItem;
import com.dw.mock_api.dto.PageResult;

import net.datafaker.Faker;

/**
 * 使用 DataFaker 生成分页、带嵌套子节点的模拟数据。
 *
 * @author huangdawei
 */
@Service
public class HierarchicalMockDataService {

	private static final String[] CHILD_DETAIL_LABELS = {"颜色", "尺码", "批次", "产地", "备注"};

	private static final String[] WEIGHT_UNITS = {"kg", "g"};

	private final NumberFormat priceFormat;

	public HierarchicalMockDataService() {
		this.priceFormat = NumberFormat.getNumberInstance(Locale.CHINA);
		this.priceFormat.setMinimumFractionDigits(2);
		this.priceFormat.setMaximumFractionDigits(2);
	}

	private String formatPrice(double price) {
		return priceFormat.format(price);
	}

	private static String pickWeightUnit(Random random) {
		return WEIGHT_UNITS[random.nextInt(WEIGHT_UNITS.length)];
	}

	/**
	 * 按页生成顶层 {@link HierarchicalMockItem}；{@code total} 为虚拟总条数，仅顶层计数。
	 *
	 * @author huangdawei
	 */
	public PageResult<HierarchicalMockItem> page(
			int page,
			int size,
			Long seed,
			int minChildren,
			int maxChildren,
			long total) {
		if (page < 1) {
			page = 1;
		}
		if (size < 1) {
			size = 10;
		}
		if (total < 0) {
			total = 0;
		}
		int lo = Math.min(minChildren, maxChildren);
		int hi = Math.max(minChildren, maxChildren);

		Random random = seed != null ? new Random(seed) : new Random();
		Faker faker = new Faker(Locale.CHINA, random);

		long offset = (long) (page - 1) * size;
		if (offset >= total) {
			return PageResult.empty(total, page, size);
		}
		int count = (int) Math.min(size, total - offset);

		List<HierarchicalMockItem> records = new ArrayList<>(count);
		for (int i = 0; i < count; i++) {
			long globalIndex = offset + i;
			records.add(buildItem(faker, random, globalIndex, lo, hi));
		}
		return PageResult.of(total, page, size, records);
	}

	/**
	 * 构建单条顶层记录及其子节点列表。
	 *
	 * @author huangdawei
	 */
	private HierarchicalMockItem buildItem(Faker faker, Random random, long globalIndex, int minChildren, int maxChildren) {
		long parentId = 10_000L + globalIndex;
		int childCount = minChildren + (maxChildren > minChildren ? random.nextInt(maxChildren - minChildren + 1) : 0);
		List<HierarchicalMockChild> children = new ArrayList<>(childCount);
		for (int c = 0; c < childCount; c++) {
			long childId = parentId * 1000L + c + 1;
			int detailCount = 1 + random.nextInt(4);
			List<HierarchicalMockChildDetail> details = new ArrayList<>(detailCount);
			for (int d = 0; d < detailCount; d++) {
				details.add(
						new HierarchicalMockChildDetail(
								childId * 100L + d + 1,
								CHILD_DETAIL_LABELS[random.nextInt(CHILD_DETAIL_LABELS.length)],
								faker.lorem().word(),
								formatPrice(faker.number().randomDouble(2, 1, 9_999))));
			}
			children.add(
					new HierarchicalMockChild(
							childId,
							faker.commerce().productName(),
							faker.code().asin(),
							faker.number().numberBetween(1, 999),
							formatPrice(faker.number().randomDouble(2, 10, 99999)),
							pickWeightUnit(random),
							details));
		}
		return new HierarchicalMockItem(
				parentId,
				faker.company().name(),
				faker.code().isbn13(true),
				faker.internet().emailAddress(),
				Instant.now().minus(faker.number().numberBetween(0, 365), ChronoUnit.DAYS),
				formatPrice(faker.number().randomDouble(2, 1000, 9999999)),
				pickWeightUnit(random),
				children);
	}
}
