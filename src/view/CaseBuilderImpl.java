package view;

import java.util.Optional;

import view.objects.ViewObject;

public class CaseBuilderImpl implements CaseBuilder {

	private Optional<ViewObject.Id> topLayerPath;
	private Optional<ViewObject.Id> border;
	private final ViewObject.Id bottomLayerPath;
	private boolean built;
	
	public CaseBuilderImpl(ViewObject.Id bottomLayerPath) {
		this.bottomLayerPath = bottomLayerPath;
		this.topLayerPath = Optional.empty();
		this.border = Optional.empty();
	}
	
	@Override
	public Case build() {
		if(this.built) {
			throw new IllegalStateException();
		}
		this.built = true;
		return new Case() {
			
			@Override
			public Optional<ViewObject.Id> getTopLayer() {
				return topLayerPath;
			}
			
			@Override
			public ViewObject.Id getBottomLayer() {
				return  bottomLayerPath;
			}
			
			@Override
			public Optional<ViewObject.Id> getBorder() {
				return border;
			}
		};
	}

	@Override
	public void setTopLayer(ViewObject.Id topLayerPath) {
		this.topLayerPath = Optional.of(topLayerPath);
	}

	@Override
	public void setBorder(ViewObject.Id border) {
		this.border = Optional.of(border);
	}

}
